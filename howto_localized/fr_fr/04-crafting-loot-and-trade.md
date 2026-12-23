[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-2.md) · [Suivant →](05-creatures-and-hazards.md)

# Artisanat, butin et commerce

## Blocs et objets désactivés

*artisanat, butin et commerce*

`<namespace>/disabled/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Retire des blocs et des objets du jeu sans les désenregistrer : les mondes gardent donc leurs ids, et supprimer le fichier ramène tout. Le contenu vanilla, celui des mods et celui des packs sont traités de la même façon, y compris les blocs et objets propres au pack, et un bloc désactivé désactive son objet tout comme un objet désactivé désactive son bloc.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Clé              | Requis | Valeur                               | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------- | ------ | ------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | non    | liste de noms de blocs et d'objets   | aucun   | Ce qui est désactivé. Un nom se terminant par `*` correspond à tous les noms qui commencent par le reste. `"@tab:building_blocks"` correspond à chaque objet de cet onglet créatif, désigné par l'id de l'onglet après `@tab:` (sans namespace, c'est `minecraft`) ; un onglet inconnu consigne une erreur qui liste les onglets connus et ne correspond à rien. `"*"` seul désigne tout                                                                                                                                                                                                                                                                                                    |
| `namespaces`     | non    | liste d'ids de mods                  | aucun   | Tous les blocs et objets du mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tags`           | non    | liste de noms de tags                | aucun   | Tous les objets du tag d'objets et tous les blocs du tag de blocs de ce nom, et les deux tags sont laissés vides. Un `#` initial est accepté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `hideOnly`       | non    | `true` ou `false`                    | `false` | `true` fait que ce fichier cache ce qu'il liste dans JEI seulement. Ces blocs et objets restent fabricables, posables et utilisables                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `untag`          | non    | liste de noms de blocs et d'objets   | aucun   | Retire les objets listés de tous les tags d'objets au chargement. Ils restent en jeu, contrairement aux objets désactivés. Les noms s'écrivent comme dans `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hideCategories` | non    | liste d'ids de types de recettes JEI | aucun   | Catégories de recettes JEI à masquer, par l'id que JEI donne à la catégorie, comme `minecraft:smelting` pour les recettes de fourneau. Chaque catégorie listée disparaît de JEI et de HEI, avec ses recettes. Lue depuis chaque fichier, quelle que soit la valeur de `hideOnly`, elle ne change rien au jeu lui-même. Un id qui n'est pas valide, ou qu'aucun plugin chargé n'enregistre, est consigné comme erreur (« Disabled file hides JEI category ») et la catégorie reste affichée comme avant. Sans JEI ou HEI, cela ne fait rien. Un pack qui masque des catégories sans fichier désactivé le fait dans un [fichier de visualisation](10-other-mods.md#fichiers-de-visualisation) |
| `fluids`         | non    | liste de noms de fluides             | aucun   | Retire les fluides listés de tous les tags de fluides au chargement. Ils restent en jeu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`       | non    | liste d'ids de mods                  | aucun   | Le fichier est ignoré sauf si tous sont chargés. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `withPlacedForm` | non    | `true` ou `false`                    | `false` | `true` désactive aussi, pour chaque objet que ce fichier sélectionne, l'objet sous lequel il est posé. Un bloc posé choisi uniquement par un tag d'objet n'est pas dans le tag de blocs désactivés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `bridges`        | non    | `true` ou `false`                    | `false` | `true` supprime aussi toute recette dont les données nomment un objet désactivé comme résultat, ou seulement des objets désactivés dans un emplacement, ce qui touche les types de recettes d'autres mods. Un fichier qui le règle sur `true` l'active pour chaque fichier désactivé                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dimensions`     | non    | liste de dimensions                  | aucune  | Limite ce que le fichier désactive pour l'utilisation, la pose, le ramassage et le balayage à ces dimensions, par nom comme `the_nether` ou par identifiant complet comme `minecraft:the_nether`. Les recettes, le butin et les échanges restent désactivés partout. Un fichier sans ce champ désactive partout                                                                                                                                                                                                                                                                                                                                                                             |

Un bloc ou un objet désactivé :

- disparaît de tous les onglets créatifs et de l'onglet de recherche, et est masqué dans JEI
- n'a aucune recette qui le fabrique ou l'utilise : toute recette de tout type qui l'a pour résultat disparaît, qu'il s'agisse d'artisanat, de cuisson, de taille de pierre ou de forge, de même que toute recette dont un emplacement ne peut être rempli que par lui. Un emplacement qui accepte aussi autre chose garde sa recette, et un emplacement de tag la perd simplement avec le tag
- est retiré de tous les tags d'objets et de blocs, et figure à la place dans `resourcedatapackloader:disabled`
- est retiré de tout tirage de butin, coffres, mobs et pêche compris, des butins de blocs et des échanges des villageois et du marchand ambulant, et une pile de cet objet qui tombe s'évapore
- ne peut être ni posé, ni utilisé, ni brandi, ni ramassé, et la pile en main est supprimée quand un joueur essaie
- est supprimé partout où une pile de cet objet apparaît : de l'inventaire et du coffre de l'Ender d'un joueur à la connexion puis chaque seconde, de tout conteneur quand un joueur l'ouvre, et des coffres et autres inventaires au chargement de leur chunk
- est retiré du monde là où il est posé : chaque bloc devient de l'air, son bloc-entité avec, au chargement de son chunk

Pour remplacer des blocs posés par autre chose au lieu de les retirer, donnez-leur une ligne `blockReplacements` telle que `thermal:tin_ore=minecraft:stone` dans le modèle de monde, voir [Remplacements](09-control-1.md#remplacements). Un bloc que le processus de remplacement échange lui est laissé. Les recettes qu'un autre mod conserve dans ses propres machines appartiennent à ce mod et ne sont pas touchées. Le masquage dans les onglets créatifs et dans JEI se fait côté client : un client vanilla affiche donc toujours l'objet. `content.disabled` dans la configuration désactive le dossier.

Pour vider un tag tout en laissant ses objets en jeu, utilisez plutôt un fichier de tag avec `"replace": true` et un `"values": []` vide, voir [Tags](03-blocks-and-items-2.md#tags).

## Verrous d'objets

*artisanat, butin et commerce*

`<namespace>/item_locks/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Masque des objets dans les onglets créatifs, la recherche créative et JEI d'un joueur tant qu'il n'a pas obtenu un progrès.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Clé                                                                                                     | Requis | Valeur                          | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | oui    | `namespace:path`                | aucun   | Le progrès qu'un joueur doit avoir obtenu pour que ces objets s'affichent chez lui. Un fichier sans progrès reste verrouillé pour tout le monde, de même qu'un fichier qui nomme un progrès qu'aucun pack ne définit ; le journal le signale au démarrage du serveur                                                                                                  |
| `names`                                                                                                 | non    | liste de noms d'objets          | aucun   | Ce qui est verrouillé. Un nom se terminant par `*` correspond à chaque nom commençant par le reste. `"@tab:building_blocks"` correspond à chaque objet de cet onglet créatif, comme dans un fichier de désactivation. `"*"` seul désigne tout                                                                                                                         |
| `namespaces`                                                                                            | non    | liste d'ids de mods             | aucun   | Chaque objet du mod                                                                                                                                                                                                                                                                                                                                                   |
| `tags`                                                                                                  | non    | liste de tags d'objets          | aucun   | Chaque objet du tag                                                                                                                                                                                                                                                                                                                                                   |
| `requires`                                                                                              | non    | liste d'ids de mods             | aucun   | Le fichier est ignoré sauf si tous sont chargés. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                                                                                                                                                                                                 |
| `recipes`                                                                                               | non    | `true` ou `false`               | `false` | `true` bloque aussi l'artisanat : une recette d'artisanat dont le résultat est l'un de ces objets affiche un emplacement de résultat vide tant que le verrou est fermé pour ce joueur, comme le fait un [verrou de recette](#verrous-de-recettes). Un joueur qui a rempli le verrou fabrique comme d'habitude                                                         |
| `message`                                                                                               | non    | texte ou `card:<id>`            | aucun   | Texte brut, pas une clé de langue, affiché en rouge avec les marques de texte habituelles (gras, italique, code) au-dessus de la barre d'accès rapide lorsque le verrou bloque un artisanat, donc seulement avec `recipes` à `true`, au plus une fois toutes les 2 secondes. `card:<id>` affiche cette carte à la place                                               |
| `withPlacedForm`                                                                                        | non    | `true` ou `false`               | `false` | `true` verrouille aussi, pour chaque objet que ce fichier sélectionne, l'objet sous lequel il est posé                                                                                                                                                                                                                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette | aucun   | Le statut qu'un joueur doit avoir, vérifié comme pour un verrou de recette. Avec `advancement` défini, un joueur a besoin des deux                                                                                                                                                                                                                                    |
| `data`                                                                                                  | non    | objet ou liste d'objets         | aucun   | Vérifications de données synchronisées que le joueur doit remplir, écrites comme le `data` d'un [passage](06-the-world-1.md#passages) de spawn. Chaque vérification doit tenir                                                                                                                                                                                        |
| `worn`                                                                                                  | non    | nom d'objet                     | aucun   | Un objet que le joueur doit porter dans un emplacement d'armure, ou dans un emplacement de Curios quand Curios est installé                                                                                                                                                                                                                                           |
| `gate`                                                                                                  | non    | identifiant de gate             | aucun   | Un [passage](06-the-world-1.md#passages) que le joueur doit avoir débloqué. Un passage que rien ne définit ne s'ouvre jamais                                                                                                                                                                                                                                          |
| `fluids`                                                                                                | non    | liste de noms de fluides        | aucun   | Chaque objet qui contient l'un de ces fluides, comme un seau rempli ou un objet réservoir. Les noms sont des identifiants de fluide complets comme `minecraft:lava`                                                                                                                                                                                                   |
| `tooltip`                                                                                               | non    | texte                           | aucun   | Une ligne ajoutée à l'infobulle d'un objet verrouillé tant que la condition `team`, `notTeam`, `anyTeam` ou de score du joueur échoue. Le client voit toujours les équipes, et un score seulement quand le tableau des scores lui a envoyé cet objectif ; un verrou qui attend `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou un progrès n'affiche donc aucune ligne |

Un objet verrouillé reste masqué dans les onglets créatifs, la recherche créative et JEI d'un joueur tant qu'il n'a pas obtenu le progrès. Cela vaut pour chaque joueur, et le serveur indique à chaque client quels verrous sont ouverts pour ce joueur.  Un verrou ne change que ce que montrent les listes : l'usage est retenu par les [Verrous de recettes](#verrous-de-recettes) et `anvils`, et les [Blocs et objets désactivés](#blocs-et-objets-désactivés) retirent un objet du jeu pour tout le monde. Plusieurs fichiers se cumulent, et un objet qui correspond à deux fichiers exige les deux progrès. Un fichier qui ne sélectionne aucun objet est ignoré, et le journal le signale. `content.itemLocks` dans la configuration désactive le dossier.

## Poids des objets

*artisanat, butin et commerce*

`<namespace>/weights/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Donne aux objets un poids porté et une limite de charge, et ralentit le joueur par paliers lorsque sa charge dépasse cette limite. Rien n'est pesé tant qu'aucun poids n'est chargé. `content.weights` dans la configuration : `true` pèse ce que chargent les packs ; `false` ne pèse rien, quoi que chargent les packs.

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
    { "worn": ["mypack:strap_belt"], "add": 25 }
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
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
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
| `wornFactor`      | non    | nombre à partir de 0       | `1.0`         | Part des emplacements d'armure et de Curios qui compte                                                                 |
| `creative`        | non    | booléen                    | `false`       | `true` : les joueurs en mode créatif sont encombrés. `false` : ils ne le sont pas. Les spectateurs ne le sont jamais   |
| `tooltip`         | non    | booléen                    | `true`        | `true` : les infobulles des objets affichent les poids, voir plus bas. `false` : elles ne les affichent pas            |
| `hud`             | non    | objet                      | voir plus bas | La barre de poids et la ligne d'inventaire, voir plus bas                                                              |
| `items`           | non    | liste d'entrées d'objets   | aucun         | Le poids de chaque objet ou groupe, voir plus bas                                                                      |

`items` est une liste d'entrées. Chacune prend `weight` (un nombre à partir de 0, obligatoire ; une entrée sans lui est ignorée et signalée dans le journal) et au moins un moyen de choisir les objets : `names` (les mêmes formes qu'ailleurs : `namespace:name`, et un `*` final pour tout nom qui commence par le reste ; un nom de bloc pèse comme son objet), `namespaces` (chaque objet du mod) ou `tags` (chaque objet de la balise d'objets, écrite `namespace:path` sans `#`). Quand plusieurs règles correspondent à un objet, la plus précise l'emporte, dans cet ordre : la clé `weight` dans le fichier propre de l'objet, du bloc ou d'une surcharge ; une entrée `names` ; `tags` ; `namespaces` ou un préfixe `*` final ; et `default`. Une clé `oreDict` n'est pas lue sur cette ligne et journalise un avertissement.

`bonuses` est une liste d'entrées qui ajoutent chacune `add` à la limite tant qu'une condition est remplie. `add` est un nombre, obligatoire, et peut être négatif. `advancement` (`namespace:path`) est rempli dès que le joueur a obtenu le progrès, et `worn` (une liste de noms d'objets) est rempli tant que l'un d'eux est porté dans un emplacement d'armure, de main secondaire ou de Curios. Une entrée sans l'une ni l'autre condition est ignorée, et le journal le signale.

`tiers` est une liste de paliers, triés par `above`, qui est un multiple de `limit` (`0.75` signifie 75 pour cent). Le palier le plus haut atteint s'applique, et les paliers ne se cumulent pas. Chaque palier prend `above` (un nombre supérieur à 0, obligatoire), `speed` (de -1 à 0, défaut `0`, la variation de vitesse de déplacement, donc `-0.25` signifie 25 pour cent plus lent), `sprint` (booléen, défaut `true`, `false` interdit de courir), `jump` (booléen, défaut `true`, `false` interdit de sauter), `exhaustion` (nombre à partir de 0, défaut `0`, épuisement de faim supplémentaire par seconde), `effects` (liste des mêmes objets que prennent les effets de nourriture, maintenue tant que le joueur reste dans le palier et rafraîchie toutes les 2 secondes, particules masquées) `color` (une couleur hexadécimale comme `FF8800`, défaut `FFFFFF`, la couleur de la barre de poids tant que le joueur est dans le palier), et `message` (texte ou clé de langue, affiché dans la barre d'action quand le joueur entre dans le palier).

Ce que voit le joueur : avec `tooltip` à `true`, l'infobulle d'un objet se termine par une ligne grise avec son poids, plus le poids de toute la pile quand il y en a plus d'un, et un conteneur porté ajoute une ligne avec le poids de son contenu. `hud` prend `show` (`never`, `tiers` ou `always`, défaut `tiers`, qui n'affiche la barre qu'une fois le premier palier atteint) et `inventory` (booléen, défaut `true`, une ligne avec le total et la limite sous la fenêtre d'inventaire). `anchor` choisit l'emplacement de la barre : `hotbar` (défaut, à droite de la barre d'accès rapide), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`. `x` et `y` (entiers, défaut `0`) la décalent ensuite en pixels d'interface, `x` vers la droite et `y` vers le bas ; rien n'est borné, donc une barre déplacée hors de l'écran ne se voit pas. La barre est pleine à `limit` multiplié par `hardLimit` (à `limit` sans `hardLimit`) et prend la `color` du palier courant. Rien de tout cela n'est affiché tant que l'option de configuration `vanillaClients` vaut `true`.

| Clé             | Type    | Défaut  | Rôle                                                                                                                                  |
| --------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | boolean | `false` | `true` : à chaque changement de palier, la barre d'action affiche leur poids, leur limite, leur palier et leur vitesse de déplacement |

`hardLimit` refuse les objets qui feraient dépasser au joueur `limit` multiplié par `hardLimit`. Avec `pickup` ou `both`, un joueur ne ramasse d'une pile lâchée que ce qui tient, le reste reste au sol, et la barre d'action indique que c'est trop lourd. Avec `take` ou `both`, un clic qui ferait dépasser au joueur le plafond est refusé et rien ne bouge : prendre dans un coffre ou un autre conteneur, un résultat d'établi ou de four, ou un conteneur porté ouvert (au prorata de `containerFactor`, donc jamais avec `1`). Un clic gauche ou un shift-clic pèse la pile entière, un clic droit la moitié arrondie au supérieur, et la barre d'action indique que c'est trop lourd. Non vérifié : un shift-clic sur un résultat d'établi ne pèse que le premier craft, et un slot d'un autre mod qui remplace `mayPickup` sans appeler l'original, comme le `SlotItemHandler` de Forge utilisé par beaucoup de blocs de stockage modés. `stackBudget` fixe la taille maximale de pile de chaque objet à `stackBudget` divisé par son poids, arrondi à l'inférieur, jamais en dessous de `stackBudgetMin` et jamais au-dessus de la taille maximale propre de l'objet. Un objet aux poids multiples selon ses métadonnées prend le plus lourd ; les objets endommageables, ceux qui s'empilent déjà à 1 et ceux qui pèsent 0 gardent leur taille maximale de pile. `/give` et les autres commandes refusent ensuite une quantité supérieure à la nouvelle taille maximale de pile.

Sont comptés comme portés : l'inventaire principal et la barre d'accès rapide, la main secondaire, la pile sur le curseur, les emplacements d'armure et de Curios (multipliés par `wornFactor`), un bloc porté avec la fonction de portage de RDPL, et les conteneurs portés selon ce que `countContents` permet. Un coffre ouvert, le coffre de l'Ender et les objets au sol ne comptent pas. `countContents` accepte `none` (seul l'objet conteneur lui-même), `rdpl` (sacs et objets conteneurs de RDPL) ou `all` (aussi tout autre objet porté qui contient des objets, comme une boîte de shulker ou le sac à dos d'un autre mod, via un gestionnaire d'objets ou les données d'entité de bloc de l'objet avec une liste `Items`, imbriqué jusqu'à 3 niveaux). `containerFactor` fixe la part du contenu d'un conteneur qui compte.

Les valeurs sont conservées en milièmes. Le total est mis à jour au ramassage, au lancer, à la fabrication, à la fonte, à l'utilisation, à la pose, à l'ouverture et à la fermeture d'un conteneur, à la connexion, à la réapparition, au changement de dimension et lors des progrès, et il est aussi vérifié toutes les demi-secondes. Une valeur incorrecte journalise une erreur nommant le fichier et est ignorée. Les opérateurs peuvent lire le total d'un joueur avec `/rdplserver weight [player]`. La vitesse est un modificateur d'attribut et ne demande aucun mod client, donc les poids fonctionnent avec les clients vanilla.

## Recettes de fourneau et combustibles

*artisanat, butin et commerce*

`<namespace>/furnace/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Ajoute et retire des recettes de fourneau. Un retrait supprime aussi les recettes correspondantes du haut fourneau, du fumoir et du feu de camp, puisque la 1.12.2 conservait toutes les recettes de cuisson dans l'unique liste du fourneau ; un ajout ne crée qu'une recette de fourneau.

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
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Entrées sous `add` :

| Clé          | Requis | Valeur           | Défaut | Rôle                                                                                                                                                                  |
| ------------ | ------ | ---------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | oui    | nom d'objet      | aucun  | Ce qui entre                                                                                                                                                          |
| `output`     | oui    | nom d'objet      | aucun  | Ce qui sort                                                                                                                                                           |
| `count`      | non    | entier           | `1`    | Combien en sortent                                                                                                                                                    |
| `experience` | non    | nombre           | `0.0`  | Expérience par objet cuit, un point au maximum : 1.0 ou plus donne un point pour chaque objet retiré, donc un `count` de 2 en donne deux. Le minerai de fer donne 0.7 |
| `time`       | non    | entier, en ticks | `200`  | Durée d'une cuisson, au moins 1                                                                                                                                       |

Un ajout dont l'entrée est déjà cuite par une autre recette est ignoré, et le journal nomme la recette qui gêne, comme le fait la 1.12.2 ; retirez cette recette dans le même fichier ou dans un fichier précédent pour la remplacer. L'exception est un ajout qui a la même entrée et la même sortie qu'une recette existante, avec un `time` différent de 200 : il règle alors seulement le temps de cette recette. Les visualiseurs de recettes et les fours de mods qui lisent le temps propre à une recette voient encore l'ancien temps.

Les entrées sous `remove` sont soit un simple nom d'objet, qui retire toutes les recettes qui le produisent, soit un objet nommant `input`, `result`, ou les deux pour affiner. Un retrait qui ne nomme ni l'un ni l'autre est ignoré et le journal le signale.

`fuel_conversions` est une liste de règles pour l'emplacement de combustible : quand un four finit de cuire un `smelted` avec `fuel` dans cet emplacement, tout le contenu de l'emplacement est remplacé par un objet `leaves`, comme une éponge mouillée avec un seau vide laisse un seau d'eau. Une règle ultérieure l'emporte. Les hauts-fourneaux et les fumoirs font de même.

| Clé       | Obligatoire | Valeur                      | Défaut | Ce que ça fait                                                                                                                                              |
| --------- | ----------- | --------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | oui         | nom d'objet, nom `#` ou `*` | aucun  | Ce qui doit être cuit                                                                                                                                       |
| `fuel`    | oui         | nom d'objet, nom `#` ou `*` | aucun  | Ce qui doit se trouver dans l'emplacement de combustible                                                                                                    |
| `leaves`  | oui         | nom d'objet                 | aucun  | Ce que l'emplacement de combustible contient ensuite. Du NBT entre accolades peut suivre le nom ; le NBT qui ne s'analyse pas est consigné à chaque cuisson |

Les fichiers s'appliquent dans l'ordre de chargement, les retraits de chaque fichier avant ses ajouts. Un retrait dans un fichier ultérieur supprime donc aussi un ajout fait par un fichier antérieur, mais n'atteint jamais un ajout qui vient après lui. Un ajout compte comme une recette de fourneau du mod auquel appartient son résultat : `blockFurnaceRecipes` et `blockedFurnaceMods` le bloquent donc comme n'importe quelle autre.

`<namespace>/fuels/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Clé        | Requis        | Valeur        | Défaut | Rôle                                  |
| ---------- | ------------- | ------------- | ------ | ------------------------------------- |
| `item`     | l'un des deux | nom d'objet   | aucun  | L'objet qui brûle                     |
| `tag`      | l'un des deux | id de tag     | aucun  | Tout ce qui est dans ce tag brûle     |
| `burnTime` | oui           | entier, ticks | `0`    | Le charbon fait 1600, une planche 300 |

## Suppressions de recettes

*artisanat, butin et commerce*

`<namespace>/recipe_removals/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Supprime des recettes. Une recette disparaît dès qu'un seul sélecteur la retient, ou, avec `match` réglé sur `all`, lorsque chaque clé listée dans le fichier la retient.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

Avec `match` réglé sur `all`, un fichier ne supprime que les recettes qui remplissent chaque clé qu'il liste. Celui-ci supprime les arcs qui prennent de la ficelle :

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Avec `match` réglé sur `all`, les `types` listés sont les types sur lesquels les autres clés sont jugées. Celui-ci supprime les recettes nommées de chaque type :

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` choisit une recette selon le NBT de son résultat, et `grid` selon la disposition dans laquelle elle est fabriquée. Ce fichier retire la recette de torche à forme :

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Celui-ci retire les recettes dont le résultat porte le tag :

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Clé               | Requis | Valeur                 | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ------ | ---------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | non    | liste de chaînes       | aucun   | Ids de mods, espaces de noms du pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `includeScripted` | non    | booléen                | `false` | `true` : ce fichier supprime aussi les recettes épargnées nommées plus bas, et juge chaque clé sur chaque type de recette ; `false` : elles restent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`           | non    | liste                  | aucun   | Noms de recettes à supprimer. Un `*` final correspond à tous les noms qui commencent par ce texte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `namespaces`      | non    | liste                  | aucun   | Toutes les recettes de ces namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `outputs`         | non    | liste de noms d'objets | aucun   | Toutes les recettes qui fabriquent l'un de ces objets. Un nom commençant par `#` est un tag d'objets et correspond à toute recette dont le résultat s'y trouve                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `inputs`          | non    | liste de noms d'objets | aucun   | Toutes les recettes dont un ingrédient correspond à l'un de ces objets. Un nom commençant par `#` est un tag d'objets. `"@tab:building_blocks"` désigne tous les objets de cet onglet créatif (`outputs` ne l'accepte pas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`           | non    | liste de textes        | aucun   | Une expression régulière Java qui correspond à une partie quelconque du nom de la recette (trouvée, non une correspondance complète ; ancrez-la avec `^` et `$`), comme `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `types`           | non    | liste                  | aucun   | Ids de types de recettes, comme `minecraft:smelting`, jamais l'id de sérialiseur comme `minecraft:crafting_shaped`. Toutes les recettes de ces types disparaissent, quel que soit le mod qui a enregistré le type. Un `*` final correspond à chaque type commençant par le texte qui le précède : `create:*` désigne tous les types de Create et `*` seul désigne tous les types. Avec `match` réglé sur `all`, les `types` listés sont les types sur lesquels les autres clés sont jugées. `minecraft:brewing` (les recettes de brassage et les mélanges vanilla) et `minecraft:anvil` (travaux à l'enclume du pack) comptent aussi comme types ; `*` et `minecraft:*` n'atteignent jamais le brassage ni l'enclume, il faut donc les nommer |
| `groups`          | non    | liste de texte         | aucun   | Chaque recette dont la chaîne `group` est l'une de celles-ci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `paths`           | non    | liste de chemins       | aucun   | Pour un type de recette dont les ingrédients ou les résultats se trouvent sous des clés JSON inhabituelles. Chaque chemin est pointé depuis le haut du JSON de la recette, comme `ingredients.0.item` ou `results.0.id`, et `inputs` et `outputs` le lisent lorsque la recette n'offre rien d'autre à lire. Un chemin absent d'une recette est ignoré sans bruit. Un chemin dont une partie est vide est consigné et ignoré                                                                                                                                                                                                                                                                                                                   |
| `match`           | non    | `any` ou `all`         | `any`   | `any` : une recette est sélectionnée quand une clé listée la retient. `all` : seulement quand chaque clé listée la retient ; dans une même clé, une seule de ses valeurs suffit. Toute autre valeur consigne une erreur et ne sélectionne rien. Chaque fichier garde son propre `match`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `outputNbt`       | non    | texte SNBT             | aucun   | Recettes dont le résultat contient ce NBT. Correspondance partielle, donc le résultat peut en contenir davantage. Fonctionne seul, sur les recettes d'artisanat ; avec d'autres clés à côté, toutes doivent être vraies                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `grid`            | non    | objet ou liste         | aucun   | Recettes fabriquées de cette façon. Un objet avec `pattern` et `key` est une disposition à forme fixe de même taille, la forme miroir acceptée, un espace étant un emplacement vide. Une liste est une disposition sans forme, de même nombre. Chaque case est un nom d'objet ou un tag d'objet `#` et doit être identique à ce que l'emplacement accepte. Ne correspond jamais aux entrées de cuisson, de brassage ou d'enclume. Fonctionne seul ; avec d'autres clés à côté, toutes doivent être satisfaites                                                                                                                                                                                                                                |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` et `paths` ne jugent que les recettes d'artisanat. `types` juge chaque type de recette, par son id de type de recette. Un fichier avec `includeScripted` juge chaque clé sur chaque type. `outputNbt` et `grid` sont jugés une fois les tags chargés aussi. Une recette que le sélecteur ne peut pas lire, comme celle d'un autre mod qui lève une erreur à la lecture, est ignorée avec une ligne de journal et n'est pas sélectionnée. Quand un type de recette n'a ni objet, ni tag, ni id que le sélecteur peut lire, le journal le dit une fois : `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` et un sélecteur qui nomme un tag d'objets sont jugés une fois les tags chargés, un instant après les recettes ; ces suppressions apparaissent donc dans la seconde ligne de journal, `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Les recettes qu'un script comme KubeJS crée sont épargnées, sauf si le fichier définit `includeScripted`.

## Échanges de recettes

*artisanat, butin et commerce*

`<namespace>/recipe_swaps/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Remplace un objet par un autre dans les recettes d'artisanat et de cuisson, sans réécrire chaque recette à la main.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Un fichier qui remplace les échanges par des restes :

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Clé         | Requis                                                                                          | Valeur             | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------- | ----------------------------------------------------------------------------------------------- | ------------------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | non                                                                                             | liste d'ids de mod | aucun  | Le fichier n'est lu que si tous ces mods sont chargés                                                                                                                                                                                                                                                                                                                                                                       |
| `swaps`     | oui, sauf si le fichier a `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | liste              | aucun  | Les échanges, appliqués dans l'ordre                                                                                                                                                                                                                                                                                                                                                                                        |
| `transfer`  | non                                                                                             | objet              | aucun  | Un fichier avec `transfer` et un objet `recipes`, sans `swaps`, fait que les recettes d'artisanat nommées transportent des données de la grille vers le résultat, comme décrit sous Transfert plus bas                                                                                                                                                                                                                      |
| `remainder` | non                                                                                             | liste              | aucun  | Un fichier avec `remainder` et un objet `recipes`, sans `swaps`, définit ce que les recettes d'artisanat nommées laissent dans la grille, à la place de ce qu'elles laissaient avant ; les entrées sont décrites plus bas. `recipes` prend les sélecteurs de [Suppressions de recettes](#suppressions-de-recettes). Les recettes qu'un script produit ne sont touchées que si le fichier règle `includeScripted` sur `true` |

Entrées sous `remainder` :

| Clé          | Requis          | Valeur                                          | Défaut             | Effet                                                                                                                                                |
| ------------ | --------------- | ----------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | oui             | nom d'objet ou nom `#`                          | aucun              | L'ingrédient consommé auquel l'entrée s'applique                                                                                                     |
| `returns`    | en mode `fixed` | nom d'objet, `"self"` ou `"none"`               | aucun              | Ce qu'il laisse. `"self"` équivaut à `reuse` et `"none"` à `none` ; les deux ne comptent qu'en mode `fixed`                                          |
| `slot`       | non             | int                                             | chaque emplacement | L'index de grille à partir de 0, comme sous Règles d'artisanat                                                                                       |
| `mode`       | non             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`            | `fixed` laisse `returns` ; `reuse` laisse l'ingrédient lui-même ; `damage` le laisse endommagé ; `none` et `destroy` laissent tous deux la case vide |
| `amount`     | non             | int                                             | `1`                | Combien sont rendus, dans les modes `fixed`, `reuse` et `damage`                                                                                     |
| `damage`     | non             | int                                             | `1`                | Dégâts ajoutés en mode `damage`. Un objet qui dépasse son maximum se brise, et un objet sans durabilité reste inchangé                               |
| `nbt`        | non             | texte SNBT                                      | aucun              | Fusionné dans le NBT de ce qui est renvoyé                                                                                                           |

Entrées sous `swaps` :

| Clé        | Requis | Valeur                     | Défaut         | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------- | ------ | -------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | oui    | objet                      | aucun          | Ce qui est remplacé : `names` (un `*` final correspond à chaque nom commençant par ce texte), `namespaces` et `tags`, les clés de [Blocs et objets désactivés](#blocs-et-objets-désactivés)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `to`       | oui    | nom d'objet ou `#tag`      | aucun          | Ce qui le remplace, comme `minecraft:iron_ingot`, ou un tag d'objet écrit avec `#`, comme `#c:ingots/iron`. Avec un tag, chaque emplacement d'une recette qui contient un objet remplacé devient ce tag, si bien que tout membre est accepté. Un tag ne peut pas être ce qu'une recette produit : quand `output` ou un chemin de résultat remplacerait un résultat par le tag, le résultat est laissé tel quel et le journal le dit. Un `to` qui n'est pas un nom d'objet ou de tag valide ignore l'entrée, et il en va de même pour un tag qui n'existe pas                                                                                                                                      |
| `output`   | non    | booléen                    | `false`        | `true` remplace aussi `from` là où il s'agit de ce qu'une recette produit. Le nombre reste, et le NBT de l'ancien résultat est supprimé. `false` : il ne remplace `from` que là où il s'agit d'un ingrédient                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `recipes`  | non    | objet                      | chaque recette | Limite l'échange aux recettes que son sélecteur choisit, avec les mêmes clés et le même `match` que [Suppressions de recettes](#suppressions-de-recettes). `recipes.types` est l'id de type de recette, comme `minecraft:smelting`. Une portée qui liste `types` couvre aussi les recettes de ces types, parcourues dans leur JSON. Une entrée avec `recipes` laisse les recettes de cuisson intactes, sauf si sa portée liste leur type. Les travaux de brassage et d'enclume ne sont échangés que si `recipes.types` les nomme                                                                                                                                                                  |
| `types`    | non    | liste de types de recettes | aucun          | Types de recettes que l'échange atteint aussi, par la chaîne JSON `type` de la recette, comme `minecraft:smoking` ou le type propre à un mod. Un `*` final correspond à chaque type commençant par le texte qui le précède : `create:*` désigne tous les types de Create, et `*` seul désigne tous les types. Un `*` ailleurs, ou un nom non valide, est consigné et ignoré. Une recette d'un type listé est parcourue dans son JSON, et non lue par type                                                                                                                                                                                                                                         |
| `except`   | non    | objet                      | aucun          | Laisse de côté les recettes qu'il sélectionne. Il prend les mêmes clés et le même `match` que `recipes`, `types` compris                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `to` + NBT | non    | chaîne                     | aucun          | `to` peut porter du NBT après son nom, comme `mod:sword{Tier:2}`. Un emplacement remplacé n'accepte alors que les objets ayant ce NBT, et un résultat remplacé le porte. 1.12.2 laisse alors les entrées de four telles quelles. Sur 1.21.1 et 26.x, chaque composant doit correspondre exactement                                                                                                                                                                                                                                                                                                                                                                                                |
| `paths`    | non    | liste de chemins           | aucun          | Nécessite `types`. Limite la recherche dans les recettes de ces types à ces emplacements, chacun un chemin pointé depuis le haut du JSON de la recette, comme `ingredients.0.item` ou `results.0.id`. Un chemin absent d'une recette est ignoré sans bruit. Un chemin dont une partie est vide est consigné et ignoré. Les chemins sans `types` sont consignés comme `has paths but no types, ignoring its paths`. Un chemin qui contient `result` ou `output` dans l'une de ses parties est traité comme un résultat, et remplacé même lorsque `output` vaut `false`. Omis, chaque partie de la recette est parcourue, et les parties dont la clé contient `result` ou `output` suivent `output` |

Une recette dont la forme remplacée ne se lit plus est laissée telle quelle, et le journal dit `Left <recipe> alone, its swapped form does not parse`. Les limites `recipes` et `except` d'un échange lisent chaque clé de [Suppressions de recettes](#suppressions-de-recettes). Attention aux deux niveaux de `types` : dans `recipes` ou `except`, c'est l'id du type de recette, comme `minecraft:smelting`, tandis que les `types` d'une entrée d'échange, et le `types` de premier niveau d'un fichier de réécriture, sont comparés à la chaîne JSON `type` de la recette, comme `minecraft:crafting_shaped`.

Un emplacement qui n'accepte que des objets `from` devient `to`. Un emplacement qui accepte aussi d'autres objets les garde et accepte `to` également, mais perd son tag, donc un objet ajouté plus tard à ce tag n'y est pas pris. Un objet `from` atteint un emplacement écrit comme un tag qui le contient, et un tag `from` atteint un emplacement qui nomme l'un de ses objets.

Un `to` écrit comme `#tag` est un échange de tag, et non d'objet. Chaque emplacement qui prenait un objet remplacé prend le tag à la place, et un emplacement qui prenait aussi d'autres objets les garde et reçoit le tag en plus. Un emplacement lui-même écrit comme un tag est laissé tel quel, et le journal le dit.

Le brassage et les travaux d'enclume ne sont touchés que lorsque `recipes.types` nomme `minecraft:brewing` ou `minecraft:anvil`, et `output` remplace alors leurs résultats aussi. Les mélanges de potions restent tels quels.

Un `to` qui correspond à son propre `from` est conservé : les autres objets de `from` sont remplacés, et un emplacement qui ne contient que `to` reste tel quel. Un ingrédient de cuisson n'est pas échangé quand `to` est déjà l'ingrédient d'une autre recette du même type, fusion, haut-fourneau, fumoir ou feu de camp, et le journal nomme cette recette.

Les échanges réécrivent les fichiers de recettes au chargement, donc ils s'exécutent à nouveau à chaque `/reload`. Les suppressions et le blocage de recettes jugent une recette d'après ce qu'elle produisait avant l'échange, comme sur 1.12.2 ; [Blocs et objets désactivés](#blocs-et-objets-désactivés), les [fichiers de four](#recettes-de-fourneau-et-combustibles) et les [verrous de recettes](#verrous-de-recettes) voient la recette échangée.

Les recettes d'artisanat et de cuisson, ainsi que chaque recette d'un type nommé dans `types`, sont réécrites, et le brassage et l'enclume le sont quand ils sont nommés. Une recette d'un autre type qui nomme un objet remplacé reste telle quelle, et le journal nomme son type une fois, avec un exemple de recette. Le journal en fait ensuite le total : `Replaced N ingredient(s) and N result(s) in N recipe(s)`, et `Left N recipe(s) alone` quand il en reste. Les recettes créées par un mod de script ne sont pas réécrites, et le journal le dit.

Transfert : un fichier qui fait garder au résultat les données d'un ingrédient et prendre des parties d'un autre :

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Clé      | Requis | Valeur                                     | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                         |
| -------- | ------ | ------------------------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | oui    | `armor`, `tool`, `weapon`, objet ou `#tag` | aucun  | L'ingrédient dont le résultat garde tout, dégâts compris. `armor`, `tool` et `weapon` correspondent par genre d'objet ; un nom d'objet ou un tag d'objets `#` correspond à cet objet ou à ce tag                                                                                                                                                                                             |
| `source` | oui    | `book`, objet ou `#tag`                    | aucun  | L'ingrédient d'où viennent les parties de `take`. `book` est un livre enchanté, dont les enchantements stockés comptent comme les siens                                                                                                                                                                                                                                                      |
| `take`   | oui    | liste                                      | aucun  | Les parties prises à `source` : `enchantments` se fusionnent sur le résultat, le niveau le plus haut l'emportant, et un enchantement que le résultat ne peut pas prendre ou qui entre en conflit avec un enchantement déjà présent est ignoré, comme sur une enclume ; `name` règle le nom personnalisé ; `damage` règle les dégâts ; `nbt` fusionne les balises NBT de la racine de la pile |

Le premier ingrédient correspondant de la grille sert pour chacun, et les deux doivent être dans des emplacements différents. Seule une recette d'artisanat simple, avec ou sans forme, accepte un transfert ; tout autre type de recette est ignoré et le journal le signale. L'aperçu du résultat, un clic normal et un shift-clic donnent tous le même résultat, et un client vanilla le voit par la mise à jour de l'emplacement. Le journal en fait le total : `Gave N crafting recipe(s) a transfer`.

Réécritures de recettes : un fichier de `recipe_swaps` qui a `template`, `edit`, `script`, ou l'un d'eux ou plusieurs, sans avoir besoin de `swaps`, modifie les recettes d'après leur JSON. Il couvre les recettes que nomment sa limite `recipes` et sa liste `types`, et quand les deux sont données, une recette doit correspondre aux deux.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Clé            | Requis                            | Valeur              | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | --------------------------------- | ------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | non                               | liste d'ids de mods | aucun   | Le fichier n'est lu que si tous ces mods sont chargés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `recipes`      | l'un de cette clé et de `types`   | objet               | aucun   | Quelles recettes, avec les mêmes clés et le même `match` que [Suppressions de recettes](#suppressions-de-recettes) : `names` (un `*` final correspond à chaque nom commençant par ce texte), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` et `paths`. Ici `types` est l'id de type de recette, tandis que le `types` de premier niveau ci-dessous est le `type` JSON de la recette. Une `regex` non valide est consignée et le fichier est ignoré                                                                                                                                                                                                    |
| `types`        | l'un de cette clé et de `recipes` | liste               | aucun   | Le `type` JSON des recettes, avec un `*` final pour un préfixe, comme dans `types` d'un échange                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `template`     | non                               | objet               | aucun   | La recette devient cet objet. Dans chaque chaîne, `{path}` est remplacé par ce que l'ancienne recette contient à ce chemin pointé, comme `{result.id}` ou `{ingredients.0.item}`. Une chaîne qui n'est qu'un marqueur prend la valeur telle quelle, qu'il s'agisse d'un nombre, d'un texte, d'un objet ou d'une liste. Un marqueur dans un texte plus long doit avoir une seule valeur, sinon la recette est laissée telle quelle et le journal dit pourquoi. Un chemin absent de l'ancienne recette laisse la recette telle quelle. Un modèle qui n'est pas un objet est consigné et ignoré. Les conditions de la recette sont gardées quand le modèle n'en a aucune |
| `edit`         | non                               | liste               | aucun   | Modifications apportées à la recette, dans l'ordre. Voir plus bas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `script`       | non                               | texte               | aucun   | JavaScript qui modifie chaque recette correspondante, voir plus bas. Pas avec `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scriptFile`   | non                               | chemin              | aucun   | Idem, comme chemin sous `scripts/` dans le même namespace, se terminant par `.js`, voir [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `before_swaps` | non                               | booléen             | `false` | `true` : la réécriture s'exécute avant les échanges d'objets. `false` : après eux                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

| Clé de `edit` | Requis                  | Valeur        | Défaut    | Rôle                                                                                                                                                                                                                                    |
| ------------- | ----------------------- | ------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`          | oui                     | texte         | aucun     | `set` place `value` à `path`, en l'ajoutant s'il manque, tant que la partie au-dessus existe. `replace` place `value` à `path` et exige que le chemin existe. `multiply` multiplie le nombre à `path` par `by`                          |
| `path`        | oui                     | chemin pointé | aucun     | Où se trouve la valeur dans le JSON de la recette, comme `cookingtime`, `result.count` ou `ingredients.0.item`. Un chemin dont une partie est vide est consigné et la modification est ignorée                                          |
| `value`       | pour `set` et `replace` | tout JSON     | aucun     | Ce qu'il faut y mettre. Un `value` manquant est consigné et la modification est ignorée                                                                                                                                                 |
| `by`          | pour `multiply`         | nombre        | aucun     | Le facteur. Un `by` absent ou non numérique est consigné et la modification est ignorée                                                                                                                                                 |
| `round`       | non                     | texte         | `nearest` | Pour `multiply` sur un nombre entier : `nearest`, `down` ou `up`. Un nombre positif n'arrondit jamais à 0, il devient 1. Un nombre écrit avec un point décimal reste décimal. Toute autre valeur est consignée et `nearest` est utilisé |

Un script de réécriture s'exécute une fois pour chaque recette correspondante, après la liste `edit` et `template` du fichier. Le script doit s'évaluer en fonction, d'où les parenthèses comme dans l'exemple. La fonction reçoit le JSON de la recette sous forme de texte, rien d'autre, et renvoie du texte JSON ou un objet, qui devient la recette. Une recette reste telle qu'elle était avant le script quand la fonction renvoie null ou rien, renvoie une valeur qui n'est pas un objet JSON, renvoie une recette qui ne se lit pas, ou échoue. Un script qui échoue ou dépasse 50 ms n'est plus appelé avant le prochain rechargement, si bien que les autres recettes de ce fichier restent telles quelles. Le journal signale chaque cas une fois par fichier et par rechargement : `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, où `<why>` vaut `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Un fichier qui a à la fois `script` et `scriptFile` est consigné comme `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both` ; sa liste `edit` et son `template` s'appliquent toujours.

Une modification qui ne peut pas s'appliquer, parce que le chemin manque pour `replace` ou `multiply` ou que le nombre n'en est pas un, laisse cette recette telle quelle, et le journal dit laquelle. Une recette dont la forme réécrite ne se lit pas est laissée telle qu'elle était, et le journal dit `Left <recipe> alone, its rewritten form from <file> does not parse`. Une modification avec un `op` autre que ces trois, ou sans `path`, est consignée et ignorée. Le journal fait le total avec `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un fichier de `recipe_swaps` qui n'a ni `swaps`, ni `template`, ni `edit`, ni `remainder`, ni `transfer` est consigné comme n'ayant pas de tableau swaps. Mettre `swaps` à `false` dans la configuration `recipes` désactive les réécritures avec les échanges. Les recettes créées par un mod de scripts ne sont pas réécrites, et le journal le dit.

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
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Clé                         | Requis | Valeur                 | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------- | ------ | ---------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | non    | `namespace:path`       | aucun    | Le progrès dont un joueur a besoin pour que ces recettes fonctionnent. Un verrou exige soit lui, soit une condition d'équipe ou de score (`team`, ou `objective` avec `scoreAtLeast`) ; si les deux sont définis, le joueur doit remplir les deux. Un fichier sans l'un ni l'autre est ignoré, et le journal le signale                                                                                                                                         |
| `team`, `notTeam`           | non    | texte ou liste         | aucun    | L'équipe du tableau des scores dans laquelle le joueur doit être (l'une d'elles, pour une liste), ou dans laquelle il ne doit pas être. `anyTeam` (`true`) exige que le joueur soit dans une équipe, et `tag` exige chaque étiquette de tableau des scores donnée, posée avec `/tag`, pour qu'une étape `RdplApi` puisse ouvrir le verrou                                                                                                                       |
| `scoreOf`                   | non    | `player` ou `team`     | `player` | De qui la ligne `objective` est lue : celle du joueur, ou la ligne de l'équipe du joueur, où les fichiers de score écrivent les totaux d'équipe                                                                                                                                                                                                                                                                                                                 |
| `anyTeam`, `tag`            | non    | booléen, liste         | aucun    | Voir la ligne `team`                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `objective`, `scoreAtLeast` | non    | texte, entier          | aucun    | Le score du joueur dans l'objectif doit être au moins celui-ci. Les deux sont nécessaires                                                                                                                                                                                                                                                                                                                                                                       |
| `dietAtLeast`               | non    | entier, 1 ou plus      | aucun    | Les repas mémorisés du joueur comptent au moins ce nombre d'aliments différents, ou, avec `dietCount` à `lifetime`, chaque aliment que le joueur a jamais mangé. Il faut un fichier de variété alimentaire, sinon la condition n'est jamais remplie                                                                                                                                                                                                             |
| `dietCount`                 | non    | `memory`, `lifetime`   | `memory` | Ce que compte `dietAtLeast` : les repas mémorisés, ou chaque aliment différent que le joueur a jamais mangé                                                                                                                                                                                                                                                                                                                                                     |
| `data`                      | non    | objet ou liste         | aucun    | Vérifications de données synchronisées que le joueur doit remplir, écrites comme le `data` d'une gate de spawn. Chaque vérification doit tenir. `data`, `worn` et `gate` comptent aussi comme un statut pour un verrou sans `advancement`                                                                                                                                                                                                                       |
| `worn`                      | non    | nom d'objet            | aucun    | Un objet que le joueur doit porter dans un emplacement d'armure, ou dans un emplacement Curios quand Curios est installé                                                                                                                                                                                                                                                                                                                                        |
| `gate`                      | non    | identifiant de gate    | aucun    | Un [passage](06-the-world-1.md#passages) que le joueur doit avoir débloqué. Un passage que rien ne définit ne s'ouvre jamais                                                                                                                                                                                                                                                                                                                                    |
| `names`                     | non    | liste                  | aucun    | Les noms de recettes à retenir. Un `*` final correspond à tous les noms qui commencent par ce texte, comme `thermalfoundation:*`. Un `*` seul correspond à chaque recette                                                                                                                                                                                                                                                                                       |
| `namespaces`                | non    | liste                  | aucun    | Toutes les recettes de ces namespaces                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `outputs`                   | non    | liste de noms d'objets | aucun    | Toutes les recettes qui fabriquent l'un de ces objets. Un nom commençant par `#` est un tag d'objets et correspond à toute recette dont le résultat s'y trouve                                                                                                                                                                                                                                                                                                  |
| `inputs`                    | non    | liste de noms d'objets | aucun    | Chaque recette dont un ingrédient correspond à l'un de ces objets. Un nom commençant par `#` est un tag d'objets. `"@tab:building_blocks"` désigne tous les objets de cet onglet créatif. `*` correspond à chaque recette                                                                                                                                                                                                                                       |
| `groups`                    | non    | liste de textes        | aucun    | Toutes les recettes dont la chaîne `group` figure parmi celles-ci                                                                                                                                                                                                                                                                                                                                                                                               |
| `regex`                     | non    | liste de textes        | aucun    | Une expression régulière Java qui correspond à une partie quelconque du nom de la recette (trouvée, non une correspondance complète ; ancrez-la avec `^` et `$`)                                                                                                                                                                                                                                                                                                |
| `types`                     | non    | liste                  | aucun    | Ids de types de recettes, comme `minecraft:smelting`, avec un `*` final pour un préfixe, comme dans [Suppressions de recettes](#suppressions-de-recettes)                                                                                                                                                                                                                                                                                                       |
| `paths`                     | non    | liste de chemins       | aucun    | Pour un type de recette dont les ingrédients ou les résultats se trouvent sous des clés JSON inhabituelles, comme dans [Suppressions de recettes](#suppressions-de-recettes)                                                                                                                                                                                                                                                                                    |
| `match`                     | non    | `any` ou `all`         | `any`    | `any` : une recette est verrouillée quand une clé listée la retient. `all` : seulement quand chaque clé listée la retient ; dans une même clé, une seule de ses valeurs suffit. Toute autre valeur consigne une erreur et ne sélectionne rien                                                                                                                                                                                                                   |
| `message`                   | non    | texte ou `card:<id>`   | aucun    | Affiché au-dessus de la barre d'accès rapide à un joueur dont ce verrou bloque l'artisanat. `card:<id>` affiche cette carte à la place. Au plus une fois toutes les 2 secondes par joueur et par fichier. Un verrou sans lui bloque en silence, comme avant                                                                                                                                                                                                     |
| `tooltip`                   | non    | texte                  | aucun    | Une ligne ajoutée à l'info-bulle d'un objet que ce fichier sélectionne par `outputs`, tant que le joueur échoue au verrou. Les verrous qui sélectionnent par `names`, `namespaces`, `regex`, `types`, `inputs` ou `groups` n'affichent aucune info-bulle, car une info-bulle connaît l'objet, pas la recette. Avec `match` réglé sur `all`, un verrou qui liste `outputs` avec une autre clé n'en affiche pas non plus, bien que la fabrication reste interdite |

Un joueur sans le progrès voit une case de résultat vide pour une recette concernée, dans une table d'artisanat, dans la grille 2x2 de l'inventaire et quand le livre de recettes remplit la grille ; celui qui l'a fabrique comme d'habitude. Les fours, les enclumes et les fabricants automatiques ne sont pas retenus. Plusieurs fichiers se cumulent, et une recette qui correspond à deux fichiers exige les deux progrès. Un fichier qui ne sélectionne aucune recette est ignoré, et le journal le signale.

## Règles d'artisanat

*artisanat, butin et commerce*

`<namespace>/craft_rules/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Modifie ce que fabriquent les recettes d'artisanat nommées, ce qu'elles laissent dans la grille et qui peut les fabriquer, joueur par joueur.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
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

| Clé               | Requis | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------ | ----------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | non    | liste de textes                                 | aucun   | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `recipes`         | oui    | objet                                           | aucun   | Les recettes d'artisanat que la règle couvre, avec les mêmes clés et `match` que [Suppressions de recettes](#suppressions-de-recettes). Un fichier qui ne sélectionne aucune recette est ignoré, et le journal le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `when`            | non    | objet                                           | aucun   | Ce que l'artisan doit remplir, chaque clé listée : les mêmes conditions de joueur que [Verrous de recettes](#verrous-de-recettes) (`tag`, `objective` avec `scoreAtLeast`, `gate` et le reste), plus `advancement` et `dimensions` (un nom comme `minecraft:the_nether`, ou une liste, il suffit d'un seul)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `includeScripted` | non    | booléen                                         | `false` | `true` : cette règle atteint aussi les recettes que des scripts ajoutent tard. `false` : elle les laisse de côté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `result`          | non    | objet                                           | aucun   | Modifications du résultat : `count` (1 ou plus, jamais au-delà de la limite de pile), `copy` (une liste de `damage`, `enchantments`, `name`, `nbt`) avec `from` (l'ingrédient dont elles viennent : `armor`, `tool`, `weapon`, `book`, un objet ou un tag d'objets `#`, comme pour `transfer` dans [Échanges de recettes](#échanges-de-recettes)), et `set` (NBT en texte fusionné dans le résultat)                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `remainders`      | non    | objet                                           | aucun   | Ce qu'un ingrédient laisse dans la grille. Soit un objet, dont chaque clé est un nom d'objet ou un tag d'objets `#` et chaque valeur l'objet laissé à sa place, soit une liste d'entrées avec un `ingredient`, un objet `returns` et les clés facultatives `slot`, `mode`, `amount`, `damage` et `nbt`, comme le décrit le tableau après les règles. `slot` est l'indice de l'emplacement dans la grille, ligne par ligne, celui de l'inventaire d'artisanat lui-même : de 0 à 8 dans une table d'artisanat et de 0 à 3 dans la grille 2x2 de l'inventaire, si bien que l'emplacement 5 n'existe pas là. L'entrée ne s'applique alors qu'à cet emplacement. Sans `slot`, elle s'applique à chaque emplacement. Un emplacement hors de la grille en cours d'artisanat écrit une ligne dans le journal qui nomme la règle et l'emplacement, et cette entrée est ignorée |
| `ingredients`     | non    | liste d'objets                                  | aucun   | Ce que la grille doit contenir pour que la recette corresponde. Chaque entrée exige au moins une pile correspondante, et toutes doivent tenir. Sinon la recette ne correspond pour personne, automatisation comprise, et aucun texte `deny` ne s'affiche. Les clés d'entrée figurent dans le tableau après les règles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hideInViewer`    | non    | booléen                                         | `false` | `true` : les recettes que ce fichier couvre sont masquées dans JEI à un joueur dont `when` n'est pas satisfait, et reviennent dès qu'il l'est. `false` : elles restent affichées. Un `script` dans `when` ne peut pas être jugé avant un artisanat, donc il ne masque rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hide`            | non    | booléen                                         | `false` | `true` : même effet, et les objets que ces recettes fabriquent sont masqués aussi, dans JEI et dans les onglets créatifs. `false` : les objets restent affichés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tooltip`         | non    | texte                                           | aucun   | Une ligne ajoutée à l'infobulle d'un objet que ce fichier sélectionne par `outputs`, tant que le joueur est hors de `dimensions` ou ne remplit pas la condition d'équipe ou un score que le client connaît. Les autres clés de `when` n'affichent aucune ligne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `deny`            | non    | texte                                           | aucun   | Affiché au-dessus de la barre d'accès rapide à un joueur dont `when` échoue, au plus une fois toutes les 2 secondes par joueur et par fichier. `card:<id>` affiche cette carte à la place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `script`          | non    | texte                                           | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il s'exécute et renvoie comme `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `args`            | non    | objet                                           | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `include`         | non    | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `scriptFile`      | non    | `scripts/<name>.js`                             | aucun   | Un script exécuté pour un joueur qui remplit `when`. Il voit `rdpl`, `player`, `result` (une copie de la pile du résultat) et `inputs` (les piles de la grille, un tableau de copies). Renvoyer une pile d'objet en fait le résultat, renvoyer `"cancel"` laisse la case de résultat vide, et toute autre valeur garde le résultat et écrit une erreur dans le journal                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

Une règle peut ne porter qu'un script à côté de `recipes`, sans aucune autre clé. Un `when` accepte les mêmes clés de script, et une règle d'artisanat dont le script renvoie `"cancel"` refuse la fabrication. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

Un joueur qui ne remplit pas `when` voit une case de résultat vide pour une recette concernée, dans une table d'artisanat, dans la grille 2x2 de l'inventaire et quand le livre de recettes remplit la grille, et `deny` s'affiche ; un joueur qui le remplit fabrique comme d'habitude. Un clic normal et un clic maj donnent le même résultat, et un client vanilla le voit par la mise à jour de la case. Une recette qu'aucune règle ne sélectionne reste intacte. `result` ne fonctionne que sur une recette d'artisanat simple, avec ou sans forme ; sur tout autre type de recette, le journal le signale et le résultat reste intact, tandis que `when`, `deny`, `remainders` et le script s'appliquent toujours. Quand plusieurs règles en sélectionnent une, elles s'appliquent dans l'ordre des fichiers, et la première dont `when` échoue arrête la vérification. La fabrication par la grille d'un autre mod, JEI et l'automatisation reçoivent le résultat et les restes modifiés, mais ni `when`, ni `deny`, ni le script. Une table d'artisanat moddée qui n'utilise pas la mise à jour de grille vanilla saute aussi `when`, `deny` et le script, si bien qu'elle fabrique la recette pour tout le monde. Les règles sont lues à chaque chargement des données du serveur : au démarrage, sur `/reload` et sur `/rdplserver reload`, et `config` `recipes.swaps` réglé sur `false` désactive ce dossier. Le journal le résume : `Gave N crafting recipe(s) a craft rule`.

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

| Clé          | Requis          | Valeur                                          | Défaut  | Rôle                                                                                                                                                                                                                                                                         |
| ------------ | --------------- | ----------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | oui             | nom d'objet ou tag d'objets `#`                 | aucun   | L'ingrédient auquel s'applique l'entrée                                                                                                                                                                                                                                      |
| `returns`    | en mode `fixed` | nom d'objet, `self` ou `none`                   | aucun   | Ce qui reste dans la grille : un objet, `self` pour réutiliser l'ingrédient, ou `none` pour rien                                                                                                                                                                             |
| `slot`       | non             | entier, 0 ou plus                               | aucun   | La case de la grille, comme dans la ligne `remainders` du tableau des règles. Sans elle, chaque case                                                                                                                                                                         |
| `mode`       | non             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed` | `fixed` laisse `returns` tel quel. `reuse` remet l'ingrédient. `damage` le remet avec `damage` retiré de sa durabilité, et l'objet se brise après sa dernière utilisation. `none` et `destroy` ne laissent rien. Un mode inconnu consigne une erreur et compte comme `fixed` |
| `amount`     | non             | entier, 1 ou plus                               | `1`     | Combien sont laissés                                                                                                                                                                                                                                                         |
| `damage`     | non             | entier, 0 ou plus                               | `1`     | Durabilité prise à chaque fabrication, pour le mode `damage`                                                                                                                                                                                                                 |
| `nbt`        | non             | texte SNBT                                      | aucun   | Fusionné à ce qui est laissé                                                                                                                                                                                                                                                 |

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

| Clé          | Requis | Valeur                               | Défaut   | Rôle                                                                                      |
| ------------ | ------ | ------------------------------------ | -------- | ----------------------------------------------------------------------------------------- |
| `ingredient` | oui    | nom d'objet, tag d'objets `#` ou `*` | aucun    | L'objet que l'emplacement de la grille doit contenir, `*` pour n'importe quel objet       |
| `slot`       | non    | entier, 0 ou plus                    | aucun    | La case de la grille, comme dans `remainders`                                             |
| `damaged`    | non    | booléen                              | `false`  | `true` : seul un objet endommagé compte                                                   |
| `tag`        | non    | texte SNBT                           | aucun    | NBT que l'objet doit contenir                                                             |
| `contains`   | non    | nom de fluide                        | aucun    | Un fluide que l'objet doit contenir                                                       |
| `count`      | non    | entier, 0 ou plus                    | `0`      | La plus petite taille de pile qui compte                                                  |
| `consume`    | non    | entier, 1 ou plus                    | `1`      | Combien sont consommés par la fabrication                                                 |
| `nbtMatch`   | non    | `subset` ou `exact`                  | `subset` | Comment `tag` est comparé au NBT de l'objet, en sous-ensemble ou en correspondance exacte |

## Générateurs

*artisanat, butin et commerce*

`<namespace>/for_each/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Un générateur écrit des fichiers de pack à partir d'un modèle, une fois pour chaque objet, bloc, entité, valeur ou recette qu'il trouve : une famille de lingots n'a donc besoin que d'un seul fichier au lieu d'une douzaine. Le premier exemple crée un objet poussière, sa recette et son modèle pour deux lingots. Le second crée une recette à partir de chaque recette que le sélecteur trouve.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Un générateur peut construire ses fichiers avec un script au lieu d'un modèle. Le script s'exécute une fois par correspondance et le lit comme `match`, avec les clés qu'utilisent les espaces réservés, de sorte que `{ingot.name}` vaut `match.name`. Il renvoie les chemins et leur JSON, et `args` et `include` fonctionnent comme dans toute définition. Un générateur qui ne fait que du script, sans sélecteur `#` ni `recipes`, n'écrit que des dossiers d'assets, et `files` peut être omis :

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Clé                                      | Requis              | Valeur                                          | Défaut | Rôle                                                                                                                                                                                                                                                                                                      |
| ---------------------------------------- | ------------------- | ----------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | non                 | liste de textes                                 | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                  |
| `for_each`                               | oui                 | objet                                           | aucun  | Ce sur quoi boucler, avec exactement un des `items`, `blocks`, `entities`, `values` ou `recipes`, et `as`, le préfixe des espaces réservés                                                                                                                                                                |
| `for_each.items`, `.blocks`, `.entities` | non                 | liste de textes                                 | aucun  | Les identifiants à faire correspondre. Chaque entrée est un identifiant, une expression régulière, `namespace:*` ou, pour `items` seulement, `#namespace:tag` pour un tag d'objets. Une entrée `#` sous `blocks` ou `entities` écrit une erreur dans le journal et est ignorée                            |
| `for_each.values`                        | non                 | liste d'objets                                  | aucun  | Une correspondance par objet. `{as.<key>}` lit cette clé de l'objet, avec des points pour les clés imbriquées                                                                                                                                                                                             |
| `for_each.recipes`                       | non                 | sélecteur de recette                            | aucun  | Sélectionne des recettes avec les mêmes clés que les [suppressions de recettes](#suppressions-de-recettes) et les [verrous de recettes](#verrous-de-recettes). Un sélecteur ne retient jamais une recette qu'un générateur a créée                                                                        |
| `for_each.as`                            | oui                 | texte                                           | aucun  | Le préfixe des espaces réservés, `ingot` dans `{ingot.id}`                                                                                                                                                                                                                                                |
| `files`                                  | non, avec un script | objet                                           | aucun  | Chaque clé est un chemin complet dans le pack et chaque valeur est le modèle JSON écrit à cet endroit. Une clé commençant par `data/` est une donnée serveur, `data/<namespace>/<dossier>/<nom>.json` ; une clé commençant par `assets/` est une donnée client, `assets/<namespace>/<dossier>/<nom>.json` |
| `script`                                 | non                 | texte                                           | aucun  | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il renvoie un objet chemin de sortie vers JSON, comme dans l'exemple ci-dessus                                                                                                                                                      |
| `args`                                   | non                 | objet                                           | aucun  | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                  |
| `include`                                | non                 | `scripts/<name>.js` ou une liste de ces chemins | aucun  | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                    |
| `scriptFile`                             | non                 | chemin                                          | aucun  | Un fichier de script exécuté comme `script`, à la place de celui-ci, jamais les deux. Il renvoie un objet chemin de sortie vers JSON, comme dans l'exemple ci-dessus                                                                                                                                      |

Les espaces réservés sont remplis dans chaque valeur de texte et chaque clé d'objet, donc ils fonctionnent dans les chemins de fichiers comme dans les noms à l'intérieur d'un modèle.

| Espace réservé                                                 | Disponible pour        | Ce qu'il contient                                                                                                                           |
| -------------------------------------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | objets, blocs, entités | L'identifiant complet, `minecraft:iron_ingot`                                                                                               |
| `{as.namespace}`, `{as.path}`                                  | objets, blocs, entités | Les deux moitiés de l'identifiant                                                                                                           |
| `{as.name}`                                                    | objets, blocs, entités | La partie nom de l'identifiant                                                                                                              |
| `{as.<key>}`                                                   | valeurs                | Cette clé de l'objet, avec des points pour les clés imbriquées                                                                              |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recettes               | Le nom de la recette, son identifiant, les deux moitiés de l'identifiant, et son groupe. Ici `r` désigne votre `as`                         |
| `{r.result.id}`, `{r.result.count}`                            | recettes               | Le résultat de la recette                                                                                                                   |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recettes               | Le premier ingrédient, et l'ingrédient numéro `N`. Un ingrédient s'écrit `namespace:item`, ou `#namespace:tag` pour un ingrédient de balise |

Un espace réservé inconnu saute cette correspondance, avec une erreur dans le journal qui le nomme ; les autres correspondances sont tout de même écrites. Une recette dont l'ingrédient est un ensemble d'objets sans rapport laisse ce champ de côté, donc un modèle qui s'en sert saute cette recette.

Les générateurs s'exécutent en quatre passes :

| Passe    | Quand elle s'exécute                                                                           | Ce qu'elle exécute                                                                                                                                                                |
| -------- | ---------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registre | À la construction du mod                                                                       | Les générateurs qui correspondent par identifiant, expression régulière ou `values`. C'est la seule passe qui peut écrire des définitions dans `items/`, `blocks/` ou `entities/` |
| tags     | À chaque rechargement des données, quand les recettes se chargent, avant la passe des recettes | Les générateurs avec un sélecteur `#`. Ils voient les tags d'objets de ce rechargement, fichiers `tags/` du pack inclus                                                           |
| recettes | À chaque rechargement des données, quand les recettes se chargent, après la passe des tags     | Les générateurs avec `for_each.recipes`                                                                                                                                           |
| assets   | Quand les ressources se chargent, côté client seulement                                        | Les générateurs dont tous les fichiers sont des modèles, textures, états de blocs, langues ou sons. Ils s'exécutent à nouveau à chaque rechargement client                        |

Un générateur de balises ou de recettes qui écrit dans `items/`, `blocks/` ou `entities/` est rejeté en entier : le journal nomme le fichier et indique que les définitions d'objets n'existent qu'avant les événements de registre. Un générateur de registre est le seul qui peut créer un nouvel objet, bloc ou entité. Sur 1.20.1, une expression régulière ou `namespace:*` dans un générateur de registre ne voit que les identifiants vanilla, car la passe de registre s'exécute à la construction du mod, avant que les autres mods enregistrent les leurs ; nommez donc les identifiants d'un autre mod dans une liste. Un générateur d'assets seul voit les identifiants de tous les mods.

Chaque type de recette est du JSON sur cette version, donc un générateur peut écrire une recette de n'importe quel type connu du jeu, y compris celui d'un autre mod. Un type qu'aucun mod n'a enregistré échoue au chargement de la recette, et le jeu le journalise comme toute autre recette qui ne se lit pas.

Les recettes des passes de balises et de recettes sont dans le même rechargement de données qui les crée, donc les suppressions, échanges et verrous de recettes les voient comme des recettes ordinaires du pack. Les autres fichiers que ces deux passes écrivent, un modèle ou une table de butin par exemple, prennent effet au rechargement suivant. Les fichiers générés agissent comme des fichiers ordinaires du pack pour les suppressions, échanges, verrous et le reste. Un fichier que le pack fournit à la main au même chemin l'emporte, et le journal le dit. `/rdplserver dump generated` écrit chaque fichier généré dans `rdpl_generated/` dans le dossier du serveur, ce qui est le moyen le plus rapide de vérifier un modèle.

Un chemin de script que la passe ne peut pas écrire, parce qu'il ne se trouve pas sous `data/<namespace>/<folder>/<name>.json` ou `assets/<namespace>/<folder>/<name>.json`, ou parce que son dossier n'est pas lu pendant cette passe, est journalisé ; seul ce chemin est ignoré, et les autres chemins sont tout de même écrits.

`/rdplserver reload` relance les générateurs juste après le scan des packs, et `/reload` aussi ; un rechargement client relance la passe d'assets. Une modification de la sortie dans `items/`, `blocks/` ou `entities/` demande un redémarrage ; la ligne de journal `Generators reload: <n> file(s) differ from startup, restart needed` indique combien de fichiers sont concernés. Quand aucun de ces fichiers n'a changé, la ligne est `Generators reload: <n> file(s) differ from startup`. Deux autres lignes dans `logs/rdpl.log` montrent ce qui a tourné : `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` et `Generators <file id>: for_each.recipes matched <n>`.

## Infobulles

*objets, blocs et enchantements*

`<namespace>/tooltips/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque ligne est une clé de langue si les fichiers de langue chargés la contiennent, et du texte brut sinon. Les lignes d'un objet sont ajoutées en dernier, en gris ; celles d'un enchantement se placent juste sous son nom, sur un livre enchanté comme sur un objet enchanté. `content.tooltips` dans la configuration désactive le dossier.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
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

| Clé           | Requis                          | Valeur                | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ------------------------------- | --------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | oui, sauf si `food` vaut `true` | nom d'objet           | aucun   | L'objet, ou l'objet d'un bloc. `#name` correspond à chaque objet de ce tag d'objets et `*` à chaque objet. Seule une entrée de `items` le prend, et une entrée plus exacte ne masque jamais une entrée générale : chaque entrée qui correspond ajoute ses lignes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `food`        | non                             | booléen               | `false` | Une entrée de `items` seulement. `true` : l'entrée ne correspond qu'aux objets alimentaires, et `item` peut alors être omis pour correspondre à toute nourriture. `false` : `item` seul désigne les objets                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `potion`      | non                             | nom de type de potion | aucun   | Une entrée de `items` seulement : les lignes ne s'affichent que sur une pile de ce type de potion, comme `minecraft:strong_healing` ou `minecraft:water`, si bien qu'une bouteille, une potion en éclat ou une potion rémanente peut porter des lignes par type. Omis, l'entrée correspond à ce que correspond son `item`. Un nom qui n'est pas un type de potion ignore l'entrée et le journal le signale                                                                                                                                                                                                                                                                                                                                                 |
| `enchantment` | oui                             | nom d'enchantement    | aucun   | L'enchantement qui reçoit les lignes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `lines`       | oui                             | liste de textes       | aucun   | Clés de langue ou texte brut, dans l'ordre. Une entrée `items` avec `clear` ou `regex` peut s'en passer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shift`       | non                             | booléen               | `false` | `true` : les lignes ne s'affichent que tant que le joueur maintient Maj, si bien qu'un objet peut porter un court indice et laisser le reste à la demande. `false` : elles s'affichent toujours                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `position`    | non                             | entier, 0 ou plus     | aucune  | Où vont les lignes. `0` les place juste sous le nom de l'objet, ou juste sous le nom de l'enchantement pour une entrée d'enchantement ; `1` les place une ligne plus bas. Un nombre au-delà de la fin de l'infobulle les ajoute à la fin. Sans lui, les lignes d'objet passent en dernier et les lignes d'enchantement juste après le nom. Un nombre négatif est journalisé et l'entrée est ignorée                                                                                                                                                                                                                                                                                                                                                        |
| `replace`     | non                             | booléen               | `false` | `true` : la première ligne de l'entrée prend la place de la ligne déjà présente à `position`, et les lignes suivantes s'ajoutent après elle. `false` : les lignes s'ajoutent sans rien retirer. Il faut `position` : sans lui le journal le signale et les lignes sont ajoutées à la fin. Rien n'est remplacé quand `position` dépasse la fin de l'infobulle                                                                                                                                                                                                                                                                                                                                                                                               |
| `when`        | non                             | objet                 | aucun   | Affiche les lignes seulement tant que les vérifications tiennent. `tag` et `noTag` : tags d'étape, comme dans [Verrous de recettes](#verrous-de-recettes). `data` : une vérification ou une liste, comme dans [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées). `worn` : un nom d'objet que le joueur qui regarde porte dans un emplacement d'armure ou, avec Curios, dans un emplacement Curios. `holds` : un objet dans l'une ou l'autre main, un nom d'objet seul ou avec du texte NBT `{...}`. `advancement` : un id de progrès que le joueur a accompli. Aussi `biomes`, `dimension`, les clés d'horloge, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` et `dietAtLeast`. Chaque clé donnée doit tenir |
| `clear`       | non                             | booléen               | `false` | Une entrée de `items` seulement. `true` : chaque ligne de l'infobulle sauf le nom de l'objet est d'abord retirée, puis les lignes de l'entrée s'ajoutent comme d'habitude                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `regex`       | non                             | texte                 | aucun   | Une entrée de `items` seulement. Une expression régulière (syntaxe Java). Chaque ligne où elle trouve une correspondance est retirée, jamais le nom de l'objet. Avec `replace` à `true`, les lignes de l'entrée prennent la place de la première ligne correspondante, et rien n'est ajouté quand aucune ligne ne correspond. `position` n'est pas nécessaire avec `regex`. Un motif invalide est journalisé avec le fichier, l'objet et le motif, et la clé est ignorée                                                                                                                                                                                                                                                                                   |

**Conditions que le client ne peut pas tester.** Un `when` qui contient `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` avec `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` n'est pas testable sur le client, si bien que cette entrée est ignorée avec une erreur.

**Effacement et correspondance.** `lines` peut être omis d'une entrée `items` qui a `clear` ou `regex`. Les lignes existantes sont comparées sans leurs codes de format, si bien que `regex` voit `Attack Damage`, jamais `+7 Attack Damage` en couleur, et le motif peut correspondre n'importe où dans la ligne. La liste contient toutes les lignes, y compris celles des attributs et des enchantements. Une entrée avec `clear` ou `regex` s'exécute après tous les autres gestionnaires du client lancés à la priorité normale ou plus haute, donc elle retire aussi les lignes que d'autres mods ajoutent de cette façon, et celles du pack : lignes de poids, de régime, de verrou, d'affixe et de châsse, et lignes des autres entrées pour le même objet. Les lignes propres à l'entrée s'ajoutent après le retrait, et les autres entrées gardent leur place. Un mod qui ajoute ses lignes à la priorité la plus basse peut s'exécuter après, et ses lignes restent. `clear` et `regex` ne fonctionnent que sur un client qui a le pack, et pas avec `vanillaClients` activé.

Une ligne peut afficher une valeur synchronisée avec `{data:name|fallback}`. Le client lit les valeurs synchronisées que le serveur lui a envoyées, si bien qu'un client sans le mod, ou un serveur avec `vanillaClients` activé, n'affiche jamais une entrée avec `when` et affiche le repli dans la ligne.

**Valeurs de l'objet.** Une ligne peut afficher une valeur stockée dans l'objet regardé. `{nbt:path}` est remplacé par la valeur trouvée à ce chemin dans la balise NBT propre de l'objet, et `{item:path}` fait de même. Le chemin s'écrit en noms séparés par des points, et une partie qui est un nombre entier désigne cette place d'une liste, en comptant à partir de 0. Cela fonctionne de la même façon dans les clés de langue et dans le texte brut.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un nombre s'affiche comme un nombre entier quand il n'a pas de fraction, et un texte s'affiche sans ses codes de couleur. Ce qui n'est pas là, une place au-delà de la fin d'une liste, ou une partie qui contient plusieurs valeurs au lieu d'un seul nombre ou d'un seul texte, ne s'affiche pas du tout. Un `{nbt:}` sans chemin, et un `{nbt:` qui n'est jamais refermé par `}`, restent dans la ligne telle qu'elle est écrite, et le vide est journalisé.

## Entrées de langue conditionnelles

*entrées de langue qui dépendent d'une condition*

`<namespace>/langgates/<name>/*.json`

Un dossier de condition regroupe des entrées de langue qu'un pack ne charge que tant que ses conditions sont remplies, par exemple une option du pack activée. Le nom du dossier est à vous de choisir. `gate.json` énonce les conditions, et chaque `<code>.json` à côté, nommé comme un fichier de `lang/` tel que `en_us.json`, ne contient que les entrées que le dossier modifie.

`assets/mypack/langgates/stupid_names/gate.json` active le dossier au moyen d'une option du pack.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` contient les entrées qu'il modifie.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Clé        | Requis | Valeur          | Défaut              | Rôle                                                                                                                                                                             |
| ---------- | ------ | --------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de textes | s'applique toujours | Ce que le `requires` de toute définition accepte : ids de mods, namespaces de packs, options `config:` et chemins `file:`. Le dossier ne s'applique que tant que tout est rempli |

Les entrées d'un dossier remplacent la même clé du fichier de langue et ajoutent celles qui lui manquent, même une clé qu'aucun fichier de langue n'a. Tant qu'aucun dossier ne s'applique, le fichier de langue est utilisé tel quel.

Les dossiers de condition sont lus à chaque chargement de la langue, donc F3+T applique une modification des fichiers. Basculer une option `config:` qu'un dossier utilise recharge les langues quand vous cliquez sur Terminé dans les options du pack, sans redémarrage.

Plusieurs dossiers se cumulent. Ils s'appliquent dans l'ordre des packs, le plus bas d'abord, puis dans un pack par nom de dossier sans tenir compte de la casse ; le dernier à fixer une clé l'emporte. Toutes les entrées `requires` d'un dossier doivent être remplies, donc deux dossiers aux conditions différentes jouent le rôle d'un « ou ». Un dossier s'applique par-dessus le fichier de langue, quel que soit le pack qui détient l'un ou l'autre, mais un fichier `lang/` d'un pack du niveau qui écrase ([Packs de ressources : qui l'emporte](01-getting-started.md#packs-de-ressources--qui-lemporte)) l'emporte toujours sur un dossier d'un pack qui n'en est pas.

Un dossier pour les clés de vanilla ou d'un autre mod se place sous ce namespace, `assets/minecraft/langgates/<name>/`, et se superpose au jar propre du mod. Pour un dossier qui ne doit s'appliquer que si un mod est installé, utilisez une entrée `file:` ou un namespace de pack : un id de mod dans `requires` qui n'est pas installé arrête le jeu et liste les mods dont les packs ont besoin. Un pack écrit pour 1.12.2 place des fichiers `<code>.lang` dans les mêmes dossiers ([Packs écrits pour 1.12.2](02-how-packs-work.md#packs-écrits-pour-1122)).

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
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Clé             | Requis | Valeur               | Défaut                                          | Rôle                                                                                                                                |
| --------------- | ------ | -------------------- | ----------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | non    | clé de traduction    | `effect.<namespace>.<name>`                     | Ce que voit le joueur                                                                                                               |
| `color`         | non    | couleur hexadécimale | `FFFFFF`                                        | Couleur des particules                                                                                                              |
| `badEffect`     | non    | booléen              | `false`                                         | `true` : compte comme nuisible, un œil d'araignée fermenté l'inverse donc. `false` : il ne compte pas comme nuisible                |
| `beneficial`    | non    | booléen              | `false`                                         | `true` : affiché comme un effet positif. `false` : il n'est pas affiché ainsi                                                       |
| `instant`       | non    | booléen              | `false`                                         | `true` : s'applique une fois au lieu de durer. `false` : s'applique dans la durée                                                   |
| `effectiveness` | non    | flottant             | `0.5`                                           | Accepté pour qu'un fichier 1.12.2 se charge, et sans effet sur toutes les lignes : le vanilla 1.12.2 ne le lit jamais non plus      |
| `attributes`    | non    | liste d'objets       | aucun                                           | `attribute` (l'id du jeu, tel que `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)                  |
| `icon`          | non    | objet                | aucun                                           | `x` et `y`, la colonne et la ligne de l'icône sur la feuille d'états 1.12.2, chacune `0` si omise. Lu uniquement sans `iconTexture` |
| `iconTexture`   | non    | chemin de texture    | l'icône RDPL, ou aucune quand `icon` est défini | Une image fournie par un pack, telle que `mypack:textures/effect/rage.png`, dessinée en entier comme icône                          |
| `noAI`          | non    | booléen              | `false`                                         | `true` : un mob avec l'effet a son IA coupée jusqu'à la fin de l'effet                                                              |

L'icône de l'effet est la texture `assets/<namespace>/textures/mob_effect/<name>.png`, de 18 par 18 comme celles du jeu, et un pack qui la fournit à cet endroit l'emporte toujours. Sinon, `iconTexture` nomme une image fournie par un pack, qui est copiée à cet endroit en entier ; `icon` seul choisit l'icône d'un effet vanilla d'après sa place sur la feuille d'états 1.12.2, `x` en largeur et `y` en hauteur à partir de 0, par exemple `{ "x": 2, "y": 1 }` pour Saut amélioré ; et un effet qui ne nomme ni l'un ni l'autre affiche l'icône RDPL.

### Comportement des potions

*potions*

| Réglage                           | Type             | Défaut  | Rôle                                                                                                                                                                        |
| --------------------------------- | ---------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | float, 0 to 16   | `1.0`   | Multiplicateur de vitesse de minage par niveau ; `0` arrête le minage                                                                                                       |
| `jump`                            | float, 0 to 16   | `1.0`   | Multiplicateur de force de saut par niveau ; `0` arrête les sauts                                                                                                           |
| `blocksSprint`                    | boolean          | `false` | `true` : un joueur sous cet effet ne peut pas courir                                                                                                                        |
| `noAI`                            | booléen          | `false` | `true` : un mob avec l'effet reste immobile, IA coupée                                                                                                                      |
| `tickDamage`                      | objet            | aucun   | Inflige des dégâts à l'entité à intervalle fixe tant que l'effet dure, avec `amount` (`1.0`), `every` (`20` ticks) et `damageType` (`magic`), ainsi que les clés ci-dessous |
| `tickDamage.perAmplifier`         | float, 0 to 1000 | `0.0`   | Dégâts ajoutés pour chaque niveau au-dessus de I                                                                                                                            |
| `tickDamage.halvesPerAmplifier`   | boolean          | `false` | `true` : chaque niveau au-dessus de I divise `every` par deux ; à 0, il frappe à chaque tick                                                                                |
| `tickDamage.fireImmuneMultiplier` | float, 0 to 100  | `1.0`   | Multiplicateur de dégâts sur les entités que le feu ne peut pas blesser                                                                                                     |
| `tickDamage.ignoresHurtTime`      | boolean          | `false` | `true` : chaque coup porte en entier, même juste après un autre                                                                                                             |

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

| Clé        | Requis | Valeur         | Défaut                 | Rôle                                                                                                                                                                                                                                                                                                                     |
| ---------- | ------ | -------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `baseName` | non    | texte          | le namespace et le nom | Nomme la potion : la clé de langue `item.minecraft.potion.effect.<baseName>`, avec `splash_potion`, `lingering_potion` ou `tipped_arrow` à la place de `potion` pour les autres formes. Une `potion_bottle` qui la contient affiche le même nom, et les clés `potion.effect.<baseName>` d'un pack 1.12.2 sont converties |
| `effects`  | oui    | liste d'objets |                        | Voir ci-dessous                                                                                                                                                                                                                                                                                                          |

Chaque effet accepte `potion` (requis), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) et `showParticles` (`true`).

### Alchimie

*potions, types de potions et alchimie*

`<namespace>/brewing/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Chaque entrée est soit `input`, `ingredient` et `output`, qui transforme un objet en un autre, soit `from`, `ingredient` et `to`, qui transforme un type de potion en un autre. `ingredient` est requis dans les deux cas, et une entrée accepte aussi `requires`, de sorte qu'une recette puisse être ignorée sans que le fichier le soit. `remove` (par défaut `false`) retire la recette décrite au lieu de l'ajouter, y compris les recettes du jeu.

## Enchantements

*artisanat, butin et commerce*

`<namespace>/enchantments/*.json`

Le chemin du fichier est le nom d'enregistrement de l'enchantement : `mypack/enchantments/venom_edge.json` enregistre donc `mypack:venom_edge`. Il se pose sur les objets de sa `category` et sur chaque objet nommé dans `items` ; la table d'enchantement le propose, le butin le porte et les villageois le vendent comme n'importe quel autre. Un fichier de [Objets liés à l'âme](#objets-liés-à-lâme) peut aussi faire d'un enchantement une marque.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Clé            | Requis | Valeur                                                                                                                              | Défaut                                           | Rôle                                                                                                                                                       |
| -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | non    | clé de traduction                                                                                                                   | `enchantment.<namespace>.<name>`                 | Ce que voit le joueur                                                                                                                                      |
| `maxLevel`     | non    | entier de 1 à 255                                                                                                                   | `1`                                              | Le niveau maximal. Une valeur hors de la plage est ramenée dans la plage, avec une ligne d'erreur                                                          |
| `rarity`       | non    | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                         | Fréquence à laquelle la table d'enchantement et le butin le choisissent : poids 10, 5, 2 ou 1                                                              |
| `slots`        | non    | liste de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                     | `["mainhand"]`                                   | Où l'objet doit être tenu ou porté pour que l'enchantement compte                                                                                          |
| `category`     | non    | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | aucune                                           | Les types d'objets qui l'acceptent. `weapon` désigne les épées et `digger` les haches, pioches et pelles                                                   |
| `items`        | non    | liste d'identifiants d'objets                                                                                                       | aucun                                            | Les autres objets qui l'acceptent, ou les seuls quand il n'y a pas de `category`                                                                           |
| `treasure`     | non    | booléen                                                                                                                             | `false`                                          | `true` : se trouve seulement dans le butin ou les échanges, jamais proposé par la table d'enchantement. `false` : la table d'enchantement peut le proposer |
| `minCost`      | non    | objet avec `base` et `perLevel`                                                                                                     | `11` et `10`                                     | La puissance d'enchantement qu'exige le niveau                                                                                                             |
| `maxCost`      | non    | objet avec `base` et `perLevel`                                                                                                     | le `base` de `minCost` plus 5, et son `perLevel` | La plus forte puissance d'enchantement à laquelle le niveau apparaît encore                                                                                |
| `incompatible` | non    | liste d'identifiants d'enchantements                                                                                                | aucun                                            | Enchantements qui refusent de partager un objet avec celui-ci, sur la table d'enchantement, l'enclume et `/enchant`. Il suffit de le lister d'un seul côté |
| `effects`      | non    | liste d'objets                                                                                                                      | aucun                                            | Ce que fait l'enchantement, voir plus bas                                                                                                                  |
| `requires`     | non    | liste d'identifiants de mods                                                                                                        | aucun                                            | Ignore le fichier quand l'un de ces mods manque                                                                                                            |

Un fichier sans `category` ni `items` est ignoré avec une ligne d'erreur dans le journal, tout comme un fichier sans emplacement utilisable. Un identifiant de `items` qu'aucun mod installé ne fournit ne gêne pas. Les coûts suivent `base + perLevel * (level - 1)`.

Chaque entrée de `effects` a un `type` :

| Type           | Clés                                    | Rôle                                                                                                                                                                                                                                                |
| -------------- | --------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Compte comme des points de protection sur l'armure portée, comme les enchantements de protection de vanilla. `from` liste `all`, `fire`, `fall`, `explosion` et `projectile` (`all` si absent, ce qui exclut les dégâts qui ignorent la protection) |
| `damage`       | `mob`, `amount`                         | Dégâts supplémentaires avec l'arme, contre les mobs `any` (par défaut), `undead`, `arthropod` ou `illager`                                                                                                                                          |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Donne un effet de potion. `on` vaut `attack` (le mob touché le reçoit, par défaut) ou `hurt` (l'attaquant le reçoit quand le porteur est touché). `potion` est requis, `duration` est en ticks (`100`) et `amplifier` va de 0 à 255 (`0`)           |

`amount` et `duration` utilisent la même paire `base` et `perLevel` que les coûts, et `protection` arrondit les deux à l'entier inférieur. Un effet `protection` sur un emplacement qui n'est pas d'armure, et un `apply_effect` qui nomme une potion inconnue, sont ignorés avec une ligne d'erreur.

Le registre des enchantements est enregistré avec le monde, comme les potions personnalisées. Retirer le pack fait passer le serveur par l'invite de Forge pour les entrées manquantes, qui demande une confirmation et fait d'abord une sauvegarde du monde ; un serveur dédié l'attend, sauf s'il est lancé avec `-Dfml.queryResult=confirm`. L'identifiant reste réservé pour qu'aucun autre enchantement ne le reprenne, les objets le gardent dans leur tag sous forme d'identifiant textuel, vanilla l'ignore tant que le pack manque, et il revient avec le pack.

## Travail à l'enclume

*artisanat, butin et commerce*

`<namespace>/anvils/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Chaque fichier est un travail.

Placez l'objet nommé dans l'emplacement gauche d'une enclume et son objet `with` dans l'emplacement droit : l'enclume propose alors l'objet de gauche avec les enchantements listés, ou son `result`, pour le nombre de niveaux indiqué ; un exemplaire de chacun est consommé sauf si un `count` en demande davantage, et le reste de chaque pile demeure dans l'enclume. Retirer le résultat peut aussi faire gagner un progrès, et l'objet peut être interdit d'usage tant que ce progrès n'est pas obtenu : une épée qui ne frappe qu'une fois travaillée.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Clé                                                                         | Requis | Valeur                                                   | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                |
| --------------------------------------------------------------------------- | ------ | -------------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | oui    | nom d'objet, une liste de noms, ou `{ "item", "count" }` |                   | Ce qui va dans l'emplacement gauche, n'importe quel objet d'une liste, et combien un travail en consomme, un par défaut ; le reste de la pile est conservé pour le suivant. `{ "item": "minecraft:coal", "count": 8 }` avec un `result` en diamant, c'est huit charbons pour un diamant                             |
| `with`                                                                      | oui    | nom d'objet, une liste de noms, ou `{ "item", "count" }` |                   | Ce qui va dans l'emplacement droit, n'importe quel objet d'une liste, et combien sont dépensés, un par défaut : `{ "item": "minecraft:coal", "count": 10 }` exige une pile d'au moins dix et en prend dix. Une enclume ne réagit jamais à un objet seul, donc chaque travail est une paire                          |
| `result`                                                                    | non    | nom d'objet, ou `{ "item", "count" }`                    | l'objet de gauche | Ce qui sort à la place de l'objet de gauche, et en quelle quantité, un par défaut, en gardant les tags de l'objet de gauche : une pioche en fer incassable et dix charbons peuvent ainsi donner une pioche en diamant incassable. Les enchantements vont sur ce qui sort                                            |
| `levels`                                                                    | non    | entier                                                   | `1`               | Les niveaux d'expérience que coûte le travail, 1 au minimum                                                                                                                                                                                                                                                         |
| `enchantments`                                                              | non    | objet nom d'enchantement vers niveau                     | aucun             | Avec quoi l'objet ressort. Un niveau qu'il possède déjà à cette hauteur ou au-dessus est laissé tel quel, et s'il n'y a rien à relever, l'enclume ne propose rien, sauf si `grants` est défini                                                                                                                      |
| `grants`                                                                    | non    | `namespace:path`                                         | aucun             | Un progrès obtenu quand le résultat est retiré. Fournissez-le sous `advancements/` avec un critère `impossible`, pour que rien d'autre ne le donne                                                                                                                                                                  |
| `locks`                                                                     | non    | booléen                                                  | `false`           | `true` : tant que le joueur n'a pas `grants`, l'objet ne peut ni frapper quoi que ce soit, ni être utilisé, ni servir à creuser ; le joueur est informé de ce qu'il attend dès qu'il le prend en main. Le placer dans l'enclume reste permis, c'est ainsi qu'on le débloque. `false` : l'objet n'est pas verrouillé |
| `advancement`                                                               | non    | `namespace:path`                                         | aucun             | Un progrès que le joueur doit avoir avant que le travail soit proposé du tout, donc sans lui l'emplacement de résultat reste vide. Contrairement à `grants`, que le travail accorde, celui-ci est exigé pour lui                                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non    | comme les clés `needs` d'un objet                        | aucun             | Les clés de statut, identiques aux `needs` d'un objet : le travail n'est proposé qu'à un joueur qui les remplit                                                                                                                                                                                                     |

Les réparations et combinaisons propres à l'enclume ne sont pas touchées : celle-ci ne répond que lorsque la gauche contient un objet nommé et que la droite contient son `with`.

Un mob avec `collectsExperience` dépense aussi ses niveaux ici. Tant qu'il tient `item` dans sa main principale et `with` dans sa main secondaire et qu'il a les `levels` à payer, il se rend à une enclume, une enclume ébréchée ou une enclume endommagée située à moins de 16 blocs en largeur et 4 en haut ou en bas, et la travaille une fois à moins de 3 blocs : les niveaux sont retirés des siens comme ils le sont pour un joueur, `with` est consommé, l'enclume s'use comme sous un joueur, et le résultat se retrouve dans sa main principale. Lorsqu'il passe sur un objet au sol que l'un des travaux d'enclume nomme sous `with`, il le ramasse dans sa main secondaire. `grants` et `locks` ne concernent que les joueurs : un mob ne gagne donc rien avec `grants` et aucun verrou ne le retient.

Le travail d'enclume d'un mob ignore `advancement` et les clés de statut, puisqu'un mob n'a ni progrès ni statut d'équipe.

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

Un fichier qui contient `match` change la façon dont l'enclume répare et combine l'objet qu'il nomme. Une clé absente garde la façon vanilla, si bien qu'un fichier avec `match` seul se comporte exactement comme vanilla. Le renommage n'est jamais touché : son niveau et le coût des travaux antérieurs que portent les objets s'ajoutent toujours à tout coût fixé ici.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Clé                                                                         | Requis | Valeur                                        | Défaut                                     | Rôle                                                                                                                                                                         |
| --------------------------------------------------------------------------- | ------ | --------------------------------------------- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | oui    | nom d'objet, `#tag` ou `*`                    |                                            | L'objet de l'emplacement gauche visé par la règle. Un nom d'objet l'emporte sur un tag et un tag sur `*` ; entre deux du même genre, le dernier fichier chargé l'emporte     |
| `advancement`                                                               | non    | `namespace:path`                              |                                            | Un progrès que le joueur doit avoir avant que la règle s'applique. Non rempli, l'enclume répond comme vanilla                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non    | comme les clés `needs` d'un objet             |                                            | Les clés de statut, identiques aux `needs` d'un objet. Non rempli, l'enclume répond comme vanilla                                                                            |
| `repairWith`                                                                | non    | nom d'objet, `#tag` ou `*`                    | le matériau de réparation propre à l'objet | Ce qui le répare depuis l'emplacement droit                                                                                                                                  |
| `repairPerUnit`                                                             | non    | nombre au-dessus de 0 jusqu'à 1               | `0.25`                                     | La part de la durabilité totale que rend chaque objet de réparation                                                                                                          |
| `repairCost`                                                                | non    | entier de 1 à 32767, ou `{ "multiplier": n }` | vanilla                                    | Les niveaux que coûte une réparation. Un nombre remplace le prix vanilla, et un multiplicateur au-dessus de 0 jusqu'à 100 le met à l'échelle, arrondi et au moins 1          |
| `combineCost`                                                               | non    | comme `repairCost`                            | vanilla                                    | La même chose pour réunir deux de ces objets                                                                                                                                 |
| `bookCost`                                                                  | non    | comme `repairCost`                            | vanilla                                    | La même chose pour un livre enchanté dans l'emplacement droit                                                                                                                |
| `penalty`                                                                   | non    | `"vanilla"`, `"none"` ou `{ "factor": n }`    | `"vanilla"`                                | Comment le coût des travaux antérieurs grandit à chaque usage. Vanilla le double et ajoute un, `none` le laisse où il est, et un facteur de 0 à 16 le multiplie et ajoute un |
| `repair`                                                                    | non    | booléen                                       | `true`                                     | `true` : l'enclume le répare. `false` : l'enclume ne le répare pas                                                                                                           |
| `combine`                                                                   | non    | booléen                                       | `true`                                     | `true` : l'enclume réunit deux de ces objets. `false` : l'enclume ne réunit pas deux de ces objets ; les livres enchantés s'appliquent toujours                              |

## Affixes et châsses

*artisanat, butin et commerce*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Les noms de fichier sont libres, seuls les dossiers sont lus, et plusieurs fichiers se cumulent. Un fichier d'affixes nomme un objet et les bonus qu'il peut tirer, et un fichier de gemme nomme un objet qui entre dans une châsse.

Un objet correspondant est tiré une seule fois, la première fois qu'un joueur le tient, et garde ce qu'il a tiré. Les gemmes entrent dans ses châsses à l'enclume pour les niveaux de la gemme. L'objet ne doit pas s'empiler. Un pack retiré laisse les valeurs tirées sur la pile.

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

| Clé       | Requis | Valeur             | Défaut | Ce que ça fait                                                                                          |
| --------- | ------ | ------------------ | ------ | ------------------------------------------------------------------------------------------------------- |
| `item`    | oui    | nom d'objet        |        | L'objet qui tire. Il ne doit pas s'empiler : un objet empilable est une erreur et le fichier est ignoré |
| `rolls`   | non    | `{ "min", "max" }` | `1`    | Combien d'affixes différents il tire                                                                    |
| `sockets` | non    | `{ "min", "max" }` | `0`    | Combien de châsses à gemme il tire                                                                      |
| `affixes` | oui    | liste d'objets     |        | Ce qu'il peut tirer, chaque entrée comme ci-dessous. Une entrée à l'attribut inconnu est ignorée        |

Chaque entrée de `affixes` accepte :

| Clé         | Requis | Valeur                                                          | Défaut | Ce que ça fait                                                                                                  |
| ----------- | ------ | --------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------- |
| `name`      | non    | texte, ou une clé de langue                                     | aucun  | La ligne que l'infobulle de l'objet montre pour lui                                                             |
| `attribute` | oui    | nom d'attribut                                                  |        | Ce qu'il change, comme `generic.attackDamage` ou `generic.maxHealth`                                            |
| `min`       | non    | nombre                                                          | `0`    | Le minimum qu'il ajoute                                                                                         |
| `max`       | non    | nombre                                                          | `min`  | Le maximum qu'il ajoute. Des valeurs égales donnent un bonus exact, sinon on tire entre les deux                |
| `operation` | non    | `0`, `1` ou `2`                                                 | `0`    | `0` ajoute à l'attribut, `1` multiplie sa base, `2` multiplie le total                                          |
| `slot`      | non    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`  | L'emplacement où l'objet doit se trouver pour que le bonus compte                                               |
| `weight`    | non    | entier                                                          | `1`    | Sa probabilité face aux autres. Les affixes d'un objet sont différents les uns des autres, tirés selon le poids |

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

| Clé         | Requis | Valeur                                                          | Défaut  | Ce que ça fait                                                                                                           |
| ----------- | ------ | --------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------ |
| `item`      | oui    | nom d'objet                                                     |         | La gemme, qui va dans la case droite de l'enclume                                                                        |
| `name`      | non    | texte, ou une clé de langue                                     | l'objet | Ce que l'infobulle montre une fois la gemme dans une châsse                                                              |
| `attribute` | oui    | nom d'attribut                                                  |         | Ce que la gemme change                                                                                                   |
| `amount`    | non    | nombre                                                          | `0`     | Ce qu'elle ajoute                                                                                                        |
| `operation` | non    | `0`, `1` ou `2`                                                 | `0`     | Comme pour un affixe                                                                                                     |
| `slot`      | non    | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`   | Comme pour un affixe                                                                                                     |
| `levels`    | non    | entier                                                          | `1`     | Les niveaux d'expérience que coûte la pose de la gemme, 1 au minimum et toujours sous le seuil de trop cher de l'enclume |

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

| Clé           | Requis | Valeur             | Défaut  | Rôle                                                                                                                                                   |
| ------------- | ------ | ------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enchantment` | oui    | nom d'enchantement |         | L'enchantement visé par le fichier                                                                                                                     |
| `off`         | non    | booléen            | `false` | Avec `true`, la table ne le propose jamais ; le butin, le commerce et les enclumes le peuvent toujours. `false` : la table le propose comme d'habitude |
| `weight`      | non    | entier, 1 ou plus  | le sien | La fréquence à laquelle il sort face aux autres ; en vanilla, cela va de 1 pour les plus rares à 10                                                    |
| `minLevel`    | non    | entier, 1 ou plus  | le sien | Le niveau le plus bas que propose la table                                                                                                             |
| `maxLevel`    | non    | entier, 1 ou plus  | le sien | Le niveau le plus haut que propose la table, qui peut dépasser le maximum propre à l'enchantement                                                      |

### Chaque objet

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Clé              | Requis | Valeur                       | Défaut                    | Rôle                                                                                                                                                                                   |
| ---------------- | ------ | ---------------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | oui    | nom d'objet, `#tag` ou `*`   |                           | L'objet posé sur la table. Un nom d'objet l'emporte sur un tag et un tag sur `*` ; entre deux du même genre, le dernier fichier chargé l'emporte                                       |
| `enchantable`    | non    | booléen                      | vanilla                   | `true` laisse la table accepter un objet que vanilla refuse, et `false` refuse un objet qu'elle accepterait                                                                            |
| `enchantability` | non    | entier, 1 ou plus            | celle de l'objet          | À quel point il prend bien les enchantements : plus c'est haut, plus les tirages sont forts et nombreux. En vanilla, cela va de 1 à 25 ; les outils en diamant ont 10 et ceux en or 22 |
| `enchantments`   | non    | liste de noms d'enchantement | ce qui convient à l'objet | Les seuls enchantements que la table peut tirer pour lui, qu'ils lui conviennent autrement ou non                                                                                      |

Un objet rendu enchantable qui n'a pas d'enchantabilité propre a aussi besoin de `enchantability`, sinon rien n'est jamais tiré pour lui.

### La table entière

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Clé             | Requis | Valeur                               | Défaut       | Rôle                                                                                                                                                                                                                                                                                                                                                            |
| --------------- | ------ | ------------------------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | non    | liste de 3 entiers, chacun 1 ou plus | tiré au sort | Le niveau que demande chaque emplacement, de haut en bas, à la place de celui tiré au sort ; ses enchantements sont aussi tirés à ce niveau                                                                                                                                                                                                                     |
| `enchantCosts`  | non    | liste de 3 entiers, chacun 0 ou plus | `[1, 2, 3]`  | Les niveaux que prend chaque emplacement une fois choisi                                                                                                                                                                                                                                                                                                        |
| `lapisCosts`    | non    | liste de 3 entiers, chacun 1 ou plus | `[1, 2, 3]`  | Le lapis-lazuli que prend chaque emplacement une fois choisi, qui doit se trouver dans la table                                                                                                                                                                                                                                                                 |
| `shelfCap`      | non    | entier, 0 ou plus                    | `15`         | Combien de bibliothèques comptent au plus                                                                                                                                                                                                                                                                                                                       |
| `shelfPower`    | non    | nombre de 0 à 16                     | `1`          | Ce que compte chaque bibliothèque, arrondi sur l'ensemble                                                                                                                                                                                                                                                                                                       |
| `keepLapis`     | non    | booléen                              | `false`      | `true` fait que le lapis-lazuli posé dans la table y reste quand l'écran se ferme, s'affiche au joueur suivant qui l'ouvre et tombe quand la table est cassée. Un second joueur qui ouvre la table alors qu'un autre l'a ouverte trouve l'emplacement vide. `false` : la table ne le garde pas, et le lapis-lazuli revient au joueur à la fermeture de l'écran. |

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

Avec `bedSetsSpawn` à `false`, l'écran du lit affiche le bouton Définir l'apparition quand le lit n'est pas le point d'apparition du joueur, une ligne bleue quand il l'est, une ligne rouge quand le joueur n'a pas encore de point d'apparition et que ce lit le deviendra, et une ligne verte une fois que le bouton l'a déplacé. Un point d'apparition défini avec `/spawnpoint` compte comme un point que le joueur possède. Avec `bedSpawnByDay`, la ligne propre à vanilla indique que le point d'apparition a été défini. Un joueur sans RDPL côté client n'a pas de bouton, et le point d'apparition reste où il était.

`sleepShare` définit la règle de jeu `playersSleepingPercentage` dans chaque dimension au démarrage du serveur ; une dimension dont le fichier `gamerules` propre nomme cette règle garde sa valeur, et un `/gamerule` d'opérateur est rétabli au prochain démarrage tant que la clé est définie. `sleepLeavesOutBelow` est le décompte propre à RDPL, donc le décompte des joueurs endormis dans la barre d'action de vanilla affiche toujours les chiffres de vanilla.

Un `rules.sleep` à `false` dans un environnement empêche une dimension de dormir du tout ([Environnements](06-the-world-1.md#environnements)).

## Butins des blocs

*artisanat, butin et commerce*

`<namespace>/block_drops/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

La table de butin d'un bloc décide de ce qu'il lâche, mais en fournir une remplace la table entière, et une table de butin ne peut pas donner d'expérience. Une règle ici nomme un bloc et ce que sa destruction lâche en plus des butins habituels, ou à leur place, expérience comprise, et laisse la table du bloc intacte.

```json
{
  "block": "minecraft:stone",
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

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Une règle peut exécuter un script à la place de ses butins, ou en plus d'eux. Celle-ci exécute un fichier de script avec un argument et un include partagé, et ne fait tomber aucun butin qui lui soit propre :

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Clé                                                                                                     | Requis              | Valeur                                      | Défaut  | Rôle                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------------------- | ------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                                                                                 | oui                 | id de bloc                                  |         | Le bloc que surveille la règle                                                                                                                                                                                                                                          |
| `properties`                                                                                            | non                 | objet propriété vers valeur                 | aucun   | Uniquement les états portant ces valeurs, comme `{ "axis": "x" }` sur une bûche ; sans cela, tous les états. Un `meta` 1.12.2 n'est pas lu                                                                                                                              |
| `replace`                                                                                               | non                 | booléen                                     | `false` | Indique si les butins habituels sont écartés avant que ceux-ci soient tirés. `true` : ils le sont. `false` : ils sont gardés                                                                                                                                            |
| `advancement`                                                                                           | non                 | `namespace:path`                            | aucun   | La règle ne compte que pour un joueur ayant ce progrès : le même bloc peut ainsi lâcher une chose avant et une autre après                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non                 | comme dans un verrou de recette             | aucun   | Le statut que le joueur qui casse le bloc doit avoir, vérifié comme pour un verrou de recette. Une casse sans joueur n'en rencontre jamais                                                                                                                              |
| `luckAtLeast`, `luckAtMost`                                                                             | non                 | flottant                                    | aucun   | L'attribut Chance du joueur doit être au moins, ou au plus, cette valeur. Une casse sans joueur n'en rencontre jamais                                                                                                                                                   |
| `once`                                                                                                  | non                 | objet                                       | aucun   | Fait que la règle ne se déclenche qu'une fois par joueur. `per` doit valoir `player` et `grant` l'identifiant d'un progrès. La règle s'applique à un joueur qui n'a pas encore ce progrès, et le progrès lui est accordé dès que la règle a été exécutée. Voir plus bas |
| `runs`                                                                                                  | non                 | id de fonction                              | aucun   | Une fonction lancée à chaque fois que la règle s'applique, en tant que le joueur qui a cassé le bloc, ou à l'emplacement du bloc quand aucun joueur ne l'a cassé. Une fonction qu'aucun pack ne fournit est journalisée                                                 |
| `where`                                                                                                 | non                 | objet                                       | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, vérifiés au niveau du bloc. Absent, cela signifie partout                                                                                                                                            |
| `when`                                                                                                  | non                 | objet                                       | aucun   | Juge le bris avec les mêmes clés que le `when` d'une carte. Absent, aucune vérification n'a lieu                                                                                                                                                                        |
| `script`                                                                                                | non                 | texte                                       | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il voit `pos`, la position du bloc, avec `drops` et `state` à côté. Renvoyer `"cancel"` efface les butins                                                                                         |
| `scriptFile`                                                                                            | non                 | `scripts/<name>.js`                         | aucun   | Un fichier de script exécuté de la même façon que `script`, à sa place                                                                                                                                                                                                  |
| `args`                                                                                                  | non                 | objet                                       | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est signalée dans le journal et ignorée                                                                                                                                                   |
| `include`                                                                                               | non                 | `scripts/<name>.js` ou une liste de ceux-ci | aucun   | Fichiers de script exécutés en premier, dans la même portée que le script                                                                                                                                                                                               |
| `drops`                                                                                                 | non, avec un script | liste de butins                             |         | Chacun est tiré séparément quand le bloc est cassé                                                                                                                                                                                                                      |

Chaque butin :

| Clé          | Requis                 | Valeur                      | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                   |
| ------------ | ---------------------- | --------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | oui, sauf `experience` | id d'objet                  |          | Ce qui est lâché                                                                                                                                                                                                                                                                                                       |
| `experience` | non                    | nombre ou `low-high`        |          | À la place d'un objet, cette quantité d'expérience sous forme d'orbes, tirée uniformément dans l'intervalle. `chance` et `silkTouch` s'appliquent comme pour un objet                                                                                                                                                  |
| `count`      | non                    | nombre ou `low-high`        | `1`      | Combien, tiré uniformément dans l'intervalle                                                                                                                                                                                                                                                                           |
| `chance`     | non                    | flottant                    | `1.0`    | La probabilité que le butin ait lieu, `0.05` signifiant une casse sur vingt                                                                                                                                                                                                                                            |
| `fortune`    | non                    | entier                      | `0`      | Jusqu'à ce nombre d'exemplaires supplémentaires par niveau de Fortune de l'outil                                                                                                                                                                                                                                       |
| `silkTouch`  | non                    | `either`, `only` ou `never` | `either` | Indique si le butin exige une récolte au Toucher de soie, la refuse, ou s'en moque. C'est le cas lorsqu'un joueur casse, avec un outil au Toucher de soie, un bloc récoltable ainsi selon la règle de 1.12.2 : un bloc plein sans bloc-entité, ou les vitres, barreaux de fer, toiles d'araignée et coffres de l'Ender |

Les règles voient toute casse qui lâche le butin du bloc, comme dans la 1.12.2 : celle d'un joueur, mais aussi les explosions, les pistons, l'eau qui coule, les mobs et un mob de pack qui creuse le bloc, qui déclenchent toutes les règles sans `advancement`. Lorsqu'une explosion réduit les butins propres du bloc, chaque objet tiré survit selon les mêmes probabilités ; l'expérience n'est pas réduite. Plusieurs règles pour un même bloc s'appliquent toutes, un `replace` sur l'une d'elles écartant d'abord les butins habituels.

Un `when` accepte aussi un membre `script`. Une règle avec un script et sans butins est valide. Le script s'exécute après la fonction `runs`, et un script qui renvoie `"cancel"` annule les butins de cette cassure. Tout le contrat du script est décrit dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

**Un tag dans `block`.** `block` peut aussi être un tag de blocs écrit avec `#`, comme `"#minecraft:logs"`, et une règle sur un tag accepte un objet `properties` facultatif qui la limite aux blocs ayant ces valeurs d'état, comme une règle sur un seul bloc. Un id de tag non valide est consigné et le fichier ignoré. Les membres sont calculés la première fois que la règle est nécessaire, puis à nouveau après un rechargement.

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
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Clé                                                                                                     | Requis | Valeur                          | Défaut                                | Rôle                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | oui    | liste d'id de blocs             |                                       | Les blocs de culture récoltés par clic droit, vanilla ou d'un pack. Un bloc que rien n'enregistre est ignoré avec une ligne dans le journal |
| `age`                                                                                                   | non    | int                             | le plus grand `age` que le bloc admet | L'âge à partir duquel une culture est mûre, pour toutes les cultures du fichier                                                             |
| `replant`                                                                                               | non    | boolean                         | `true`                                | Si la culture retourne à l'âge 0 sur place (`true`), ou disparaît une fois ses drops sortis (`false`)                                       |
| `requires`                                                                                              | non    | liste de chaînes                | aucun                                 | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                             |
| `advancement`                                                                                           | non    | texte                           | aucun                                 | Un progrès que le joueur doit avoir pour que ce fichier fonctionne pour lui. Sans lui, le fichier s'applique à tous                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette | aucun                                 | Le statut qu'un joueur doit avoir pour que ce fichier fonctionne pour lui, vérifié comme pour un verrou de recette                          |

Tout bloc avec une propriété entière `age` peut être nommé. Une culture pas mûre, un joueur accroupi et un spectateur en restent au clic droit habituel. Les drops sont ceux que donnerait la casse de la culture, avec la Fortune de l'outil tenu et toutes les règles de Butins des blocs, et la replantation y retire une graine de la culture s'ils en contiennent une. La tâche `harvestFarmland` du villageois est distincte et inchangée.

## Minage de filons

*artisanat, butin et commerce*

`<namespace>/veins/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Casser un minerai à la pioche ne casse normalement que ce seul bloc. Un fichier ici nomme un groupe de blocs et les outils qui le minent d'un seul coup : quand un joueur en survie casse un bloc du groupe avec l'un de ces outils en main principale, les blocs de même nature qui le touchent sont cassés aussi, les plus proches d'abord, jusqu'à une limite. Sans fichier, rien ne change, et un pack qui veut laisser le choix au joueur met une entrée `config:` dans `requires`, comme décrit dans Options de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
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
| `advancement`                                                                                           | non    | texte                                                                                                          | aucun  | Un progrès que le joueur doit avoir pour que ce groupe fonctionne pour lui. Sans lui, le groupe s'applique à tous                                                    |
| `requires`                                                                                              | non    | liste de chaînes                                                                                               | aucun  | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                                                                                | aucun  | Le statut qu'un joueur doit avoir pour que ce groupe fonctionne pour lui, vérifié comme pour un verrou de recette. Un faux joueur n'active jamais le minage de filon |

Se toucher veut dire partager une face, une arête ou un coin, si bien qu'un bloc a 26 voisins. En survie seulement : les joueurs en créatif et les spectateurs cassent un seul bloc comme d'habitude. Cela s'arrête quand l'outil se brise ou que la barre de faim du joueur tombe à 0. Chaque bloc supplémentaire donne ses drops habituels, avec la Fortune de l'outil tenu et toutes les règles de Butins des blocs, et use l'outil d'une utilisation. Cela ne s'applique pas à un bloc qu'un groupe de dureté conserve. Ce sont des données de pack côté serveur seulement, sans rien à prévoir côté client. Un fichier sans blocs ni outils valides est ignoré avec une ligne d'erreur.

## Colonnes qui tombent

*artisanat, butin et commerce*

`<namespace>/columns/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Quand un joueur casse un bloc, la suite de blocs qui tombent listés juste au-dessus de lui casse aussi, jusqu'à une limite. Chaque bloc déclenche son propre événement de cassure, donc les protections peuvent l'arrêter, et la colonne ne subit aucune usure d'outil et ne tient compte ni de la Fortune, ni du Toucher de soie, ni de la fonte, ni de la faim, quoi que le joueur tienne en main.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Clé                                                                                                     | Requis | Valeur                                                                                                         | Défaut  | Rôle                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | non    | liste de chaînes                                                                                               | aucun   | Ids de mods qui doivent être chargés, comme ailleurs.                                                                                                                                                   |
| `blocks`                                                                                                | oui    | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté |         | Correspondances de blocs, dans la même forme que `blocks` du minage de filons.                                                                                                                          |
| `limit`                                                                                                 | non    | int, de 1 à 256                                                                                                | `256`   | Nombre maximal de blocs retirés au-dessus du bloc cassé.                                                                                                                                                |
| `includeSelf`                                                                                           | non    | bool                                                                                                           | `false` | `true` : casser un bloc listé retire aussi les blocs listés au-dessus de lui. `false` : il ne retire que le bloc cassé.                                                                                 |
| `unlessSneaking`                                                                                        | non    | bool                                                                                                           | `false` | `true` : un joueur accroupi ne casse que ce seul bloc. `false` : être accroupi ne change rien.                                                                                                          |
| `dropRules`                                                                                             | non    | bool                                                                                                           | `false` | Avec `true`, les drops de chaque bloc de colonne passent par toutes les règles de la section Drops de blocs, comme une récolte de culture. Avec `false`, ces règles ne voient pas les drops de colonne. |
| `alternate`                                                                                             | non    | objet avec `item` et `chance` (0 à 1)                                                                          | aucun   | Chaque bloc de la colonne donne `item` à un jet réussi, ou son propre objet de bloc en cas d'échec. Sans lui, chaque bloc donne ses drops normaux à Fortune 0.                                          |
| `advancement`                                                                                           | non    | texte                                                                                                          | aucun   | Un progrès que le joueur doit avoir pour que ce fichier fonctionne pour lui. Sans lui, le fichier s'applique à tous.                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                                                                                | aucun   | Le statut qu'un joueur doit avoir pour que ce fichier fonctionne pour lui, vérifié comme pour un verrou de recette.                                                                                     |

Les faux joueurs ne la déclenchent jamais, et les joueurs en créatif ne reçoivent aucun drop. Les fichiers se cumulent ; le premier fichier dont les blocs contiennent le bloc au-dessus du bloc cassé est utilisé. Au chargement, le journal affiche `Loaded N falling column group(s)`, et un fichier qui nomme un bloc non enregistré ou un `alternate` invalide signale une erreur.

## Dégradation des feuilles

*artisanat, butin et commerce*

`<namespace>/leaf_decay/*.json`

Le nom du fichier est libre, seul le dossier est lu, un fichier contient une règle, et plusieurs fichiers se cumulent. Un premier fichier demande un redémarrage, car les accroches de dégradation ne sont enregistrées au démarrage que si un fichier existe alors.

Quand un bloc proche de feuilles change, chaque feuille que la mise à jour atteint et que vanilla laisserait se dégrader est programmée pour un tick de dégradation après un délai aléatoire entre `minTicks` et `maxTicks`, au lieu d'attendre les ticks aléatoires de vanilla. C'est ensuite la dégradation de vanilla elle-même qui décide si chaque feuille tombe vraiment : les feuilles encore reliées à une bûche restent, et les feuilles posées par un joueur ne sont jamais touchées.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Clé          | Requis       | Valeur                                                                                                                | Défaut                | Rôle                                                                                                                                |
| ------------ | ------------ | --------------------------------------------------------------------------------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non          | liste de chaînes                                                                                                      | aucun                 | Ids de mods qui doivent être chargés, comme ailleurs.                                                                               |
| `blocks`     | un des trois | liste d'id de blocs, ou objets avec `block` et une carte facultative `properties` des noms d'états vers leurs valeurs | aucun                 | Blocs de feuilles couverts par la règle.                                                                                            |
| `tag`        | un des trois | liste d'id de tags de blocs                                                                                           | aucun                 | Tags de blocs dont les blocs sont couverts par la règle, comme `minecraft:leaves`.                                                  |
| `all`        | un des trois | bool                                                                                                                  | `false`               | `true` : toute feuille que vanilla laisse se dégrader est couverte. `false` : les deux autres clés décident des feuilles couvertes. |
| `except`     | non          | objet avec `blocks` et `tag`                                                                                          | aucun                 | Feuilles que la règle ne couvre pas, même si les clés ci-dessus les nomment, dans les mêmes formes.                                 |
| `dimensions` | non          | liste d'identifiants de dimensions, comme `minecraft:overworld` ou `minecraft:the_nether`                             | toutes les dimensions | Les dimensions où la règle s'applique. Les noms et les numéros ne correspondent pas.                                                |
| `minTicks`   | non          | int, de 1 à 1200                                                                                                      | `10`                  | Délai le plus court avant le tick de dégradation d'une feuille.                                                                     |
| `maxTicks`   | non          | int, de 1 à 1200                                                                                                      | `60`                  | Délai le plus long. Il ne doit pas être inférieur à `minTicks`.                                                                     |

Une règle a besoin d'au moins une des clés `blocks`, `tag` ou `all` ; un fichier sans aucune est ignoré avec une ligne d'erreur, tout comme celui dont `maxTicks` est inférieur à `minTicks`. La première règle, dans l'ordre des fichiers, qui couvre la feuille et la dimension sans l'exclure fixe le délai. Seules les feuilles que vanilla laisse se dégrader sont couvertes. Les feuilles de Dynamic Trees ne sont jamais touchées, même si un fichier les liste. C'est une donnée de pack serveur qui ne demande rien au client ; sans fichier, aucun travail en plus et les feuilles se comportent comme aujourd'hui. Un chargement affiche `Loaded N leaf decay rule(s)`, et un fichier qui ne nomme aucun bloc enregistré ni aucun tag affiche `Leaf decay <key> names no registered blocks, ignoring it`.

## Règles de croissance des arbres

*artisanat, butin et commerce*

`<namespace>/tree_growth/*.json`

Une règle donne des arbres en croissance aux pousses qui ne sont pas les vôtres : celles de vanilla ou d'un autre mod. Elle a les mêmes clés de croissance que le bloc `sapling` de [Pousses](03-blocks-and-items-1.md#pousses), et n'enregistre rien. Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Clé                                      | Requis | Valeur                     | Défaut                                   | Rôle                                                                                                                                                                                                                                                                                            |
| ---------------------------------------- | ------ | -------------------------- | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                               | oui    | une cible ou une liste     |                                          | Les états de pousse que la règle prend. Une cible est `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}`, ou une étiquette de bloc `"#minecraft:saplings"`. Quand deux règles correspondent à un même état, la première chargée l'emporte et l'autre journalise un avertissement |
| `chance`                                 | non    | nombre de `0` à `1`        | aucun : le tick aléatoire du bloc décide | Chance qu'un tick aléatoire ou de croissance compte, `0.2` pour une sur cinq. Quand elle est donnée, RDPL décide du tick aléatoire de la pousse au lieu du bloc                                                                                                                                 |
| `light`                                  | non    | entier, comme dans Pousses | aucun : le tick aléatoire du bloc décide | Quand elle est donnée, RDPL décide du tick aléatoire de la pousse au lieu du bloc                                                                                                                                                                                                               |
| toute autre clé de croissance de Pousses | non    | comme dans Pousses         | comme dans Pousses                       | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` et `waterRange` fonctionnent de la même façon ici                                                                              |

Sans `trees`, une règle ne change que ce que ses autres clés changent. Une règle sans autre clé que `saplings` journalise un avertissement et ne fait rien.

Une règle ne lit jamais `stages`, `soil`, `log`, `leaves`, `height`, `structure` ni `structures` : l'étape propre au bloc, son test de survie et son propre arbre décident de cela. Une règle qui nomme l'un de vos blocs `sapling` RDPL est ignorée avec un avertissement, parce que le JSON de ce bloc est sa règle. Un bloc correspondant sur lequel on ne peut pas utiliser de poudre d'os et qui ne reçoit aucun tick aléatoire est ignoré avec un avertissement, car RDPL n'a aucun moyen de le faire pousser.

Les pousses de Dynamic Trees restent toujours à Dynamic Trees. Une règle qui en nomme une est ignorée et le journal le dit.

La croissance par chance et par tick aléatoire demande un randomTickSpeed supérieur à 0 ; à 0, rien de ce genre ne pousse. Une pousse que la génération du monde ou une structure a placée sous une règle `time` ne démarre qu'à partir d'un tick aléatoire, donc à randomTickSpeed 0 elle attend, alors qu'une pousse posée par un joueur pousse.

## Propagation des fleurs

*artisanat, butin et commerce*

`<namespace>/flower_spreads/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

La poudre d'os sur l'herbe fait pousser de l'herbe haute et les fleurs propres au biome. Un fichier ici ajoute autour du bloc des fleurs de votre choix, de n'importe quel mod, qu'un joueur ou un distributeur utilise la poudre d'os. La pousse vanilla continue de fonctionner, donc ces fleurs viennent en plus. Sans fichier, rien ne change ; un pack qui veut que le choix revienne au joueur met une entrée `config:` dans `requires`, comme décrit dans Options de pack.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Clé        | Requis | Valeur                                                                                                         | Défaut                                                                    | Rôle                                                                                                                                                                                                                    |
| ---------- | ------ | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes                                                                                               | aucun                                                                     | Ids de mods qui doivent être chargés, ou options `config:`, comme ailleurs.                                                                                                                                             |
| `on`       | non    | liste d'id de blocs, avec `meta` (1.12.2) ou `properties` (1.20.1 et suivantes) comme dans un groupe de dureté | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 et suivantes) | Blocs sur lesquels la poudre d'os est utilisée. Tout bloc que la poudre d'os peut faire pousser convient, comme une culture.                                                                                            |
| `flowers`  | non    | liste d'id de blocs, avec `meta` ou `properties`                                                               | aucun                                                                     | Fleurs à placer. Un bloc sans `meta` ni `properties` place n'importe lequel de ses états.                                                                                                                               |
| `oreDict`  | non    | liste de noms de minerai (1.12.2 seulement)                                                                    | aucun                                                                     | Chaque bloc enregistré sous ces noms de minerai est ajouté aux fleurs.                                                                                                                                                  |
| `tag`      | non    | liste de tags de blocs (1.20.1 et suivantes)                                                                   | aucun                                                                     | Chaque bloc de ces tags est ajouté aux fleurs.                                                                                                                                                                          |
| `everyMod` | non    | bool                                                                                                           | `false`                                                                   | `true` : chaque fleur de chaque mod est ajoutée : sur 1.12.2 chaque bloc de fleur, sur 1.20.1 et suivantes le tag `minecraft:small_flowers` sans la rose wither. `false` : seules les fleurs de la liste sont ajoutées. |
| `radius`   | non    | int, de 1 à 8                                                                                                  | `3`                                                                       | Distance maximale du bloc, en cercle, où les fleurs peuvent se trouver.                                                                                                                                                 |
| `count`    | non    | int, de 1 à 64                                                                                                 | `4`                                                                       | Nombre maximal de fleurs placées par utilisation de poudre d'os.                                                                                                                                                        |

Une fleur ne va que dans l'air, à un bloc au-dessus du niveau du sol du bloc utilisé ou un bloc plus haut ou plus bas, et seulement là où cette fleur peut tenir, jamais dans le bloc juste au-dessus du bloc utilisé. La liste de fleurs est lue à chaque utilisation, donc les tags et noms de minerai que d'autres mods remplissent tard comptent quand même. Les fichiers se cumulent ; le premier fichier dont `on` contient le bloc est utilisé. Un fichier doit avoir au moins un de `flowers`, `oreDict`, `tag` ou `everyMod`. Au chargement, le journal affiche `Loaded N flower spread rule(s)`, et un fichier sans bloc `on` enregistré ou sans source de fleurs journalise une erreur et est ignoré. Sur 1.20.1 et suivantes, un fichier qui utilise `oreDict` journalise un avertissement pour utiliser `tag`. Ce sont des données serveur, et rien n'est nécessaire côté client.

## Portage

*artisanat, butin et commerce*

`<namespace>/carries/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Un joueur qui s'accroupit et fait un clic droit la main principale vide ramasse un bloc ou un mob de la liste, et accroupi, un clic droit sur un bloc le repose sur la face visée. Un bloc porté garde les données de son bloc-entité et un mob porté toutes ses données d'entité. Le porteur avance à demi-vitesse, une ligne de la barre d'action indique ce qu'il porte, et cette charge reste dans les données du joueur après la mort et la reconnexion.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Clé                                                                                                     | Requis | Valeur                                            | Défaut  | Rôle                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ------ | ------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | non    | liste d'ids de bloc ou d'objets de correspondance | aucun   | Les blocs qui peuvent être portés, vanilla ou d'un pack. Chaque entrée s'écrit comme une entrée `blocks` du Minage de filons : un id ou un objet avec `block` et `properties`. Un bloc qu'aucun mod n'enregistre est ignoré avec une ligne de journal                                                         |
| `mobs`                                                                                                  | non    | liste d'id d'entités                              | aucun   | Les mobs qui peuvent être portés, par id d'entité, vanilla ou d'un pack. Un id qu'aucun mod n'enregistre est ignoré avec une ligne de journal                                                                                                                                                                 |
| `onDeath`                                                                                               | non    | `keep`, `drop`, `release`                         | `keep`  | Ce qui arrive à un portage quand son porteur meurt. `keep` : il reste dans les données du joueur. `drop` : un bloc tombe sous forme d'objet, un mob est relâché. `release` : un bloc est posé à l'endroit où le joueur est mort, ou tombe sous forme d'objet si cet endroit est occupé, et un mob est relâché |
| `includeVariants`                                                                                       | non    | boolean                                           | `false` | `true` : les mobs listés dans ce fichier couvrent aussi les variantes d'entités qui en dérivent. `false` : seuls les identifiants exacts sont retenus                                                                                                                                                         |
| `requires`                                                                                              | non    | liste de chaînes                                  | aucun   | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme pour toute définition                                                                                                                                                                                               |
| `advancement`                                                                                           | non    | texte                                             | aucun   | Un progrès que le joueur doit avoir pour ramasser ce que ce fichier liste. Sans lui, le fichier s'applique à tous                                                                                                                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non    | comme dans un verrou de recette                   | aucun   | Le statut qu'un joueur doit avoir pour ramasser ce que ce fichier liste, vérifié comme pour un verrou de recette. Un joueur qui ne l'a pas reçoit le message de refus habituel                                                                                                                                |

Ids seulement, pas de tags. Les structures de deux blocs, comme les portes, les grandes plantes et les lits, ne peuvent pas être portées, ni les blocs protégés ou de dureté inférieure à 0. Les passagers d'un mob descendent quand on le ramasse, la laisse n'a pas de traitement particulier et rien n'est dessiné sur le porteur. Les données portées ne passent pas par le data fixer lors des mises à jour du jeu, et une charge dont le bloc ou le mob ne se résout plus est effacée avec une ligne d'erreur dans le journal. Un mob de pack accroupi qui a une interface de stockage est ramassé au lieu de l'ouvrir.

## Portes appariées

*artisanat, butin et commerce*

`<namespace>/paired_doors/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Une porte placée à côté d'une autre, avec des gonds en miroir, bouge avec elle. Quand un joueur en utilise une, qu'un signal de redstone la change, ou qu'un mob l'ouvre ou la ferme, son partenaire s'ouvre ou se ferme à l'identique, si bien qu'une double porte se comporte comme une seule porte. Sans fichier rien ne change ; un pack qui veut que l'appariement soit un choix du joueur met une entrée `config:` dans `requires`, comme décrit sous Options de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Clé              | Requis | Valeur                                       | Défaut  | Rôle                                                                                                                                                                                                                                                                                           |
| ---------------- | ------ | -------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | non    | liste de chaînes                             | aucun   | Ids de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                                            |
| `blocks`         | non    | liste d'ids de bloc ou d'objets avec `block` | aucun   | Les portes que cette règle couvre. N'écrire que des ids : l'état de bloc d'une porte porte son orientation, ses gonds et son état ouvert, pas son type, donc il ne peut pas isoler une porte. Une règle a besoin de `blocks`, `tag` ou `all`, sinon elle journalise une erreur et est ignorée. |
| `tag`            | non    | liste d'ids de tag de bloc                   | aucun   | Tags de blocs dont les portes sont couvertes par cette règle. Un tag qui n'est pas un id de tag valide journalise une erreur et est laissé de côté.                                                                                                                                            |
| `all`            | non    | booléen                                      | `false` | `true` : chaque porte de chaque mod compte, sans liste. `false` : seules les portes de la liste comptent.                                                                                                                                                                                      |
| `unlessSneaking` | non    | booléen                                      | `true`  | `true` : un joueur accroupi ne bouge que la porte qu'il a utilisée. `false` : être accroupi ne change rien.                                                                                                                                                                                    |
| `mobs`           | non    | booléen                                      | `false` | `true` : une porte changée par un mob, une commande ou du code d'un autre mod entraîne aussi son partenaire. `false` garde le comportement actuel, et le partenaire ne bouge pas.                                                                                                              |

Deux portes s'apparient quand le partenaire se trouve juste à côté de la porte, a des gonds en miroir et la même orientation, est couvert par la même règle, est dans le même état ouvert que la porte avant le changement, et peut être ouvert à la main de la même façon. Une porte qu'on ne peut pas ouvrir à la main, comme la porte en fer, ne s'apparie qu'avec une autre porte de ce genre et suit le redstone et les mobs, mais un clic à la main ne bouge jamais l'une d'elles. Un signal de redstone sur l'une des deux les bouge toutes les deux, et un partenaire que le redstone maintient alimenté n'est jamais refermé par la paire. Tout ce qui n'est ni un clic de joueur ni du redstone compte comme un changement de mob, et le partenaire le suit seulement si `mobs` est vrai. Un clic ne bouge le partenaire que si le joueur peut utiliser les deux portes selon les règles de claim, et un changement de redstone ou de mob seulement si les deux portes ont le même propriétaire de claim. Les faux joueurs ne bougent jamais une paire, et les trappes et portillons ne sont pas inclus. Un chargement journalise `Loaded N paired door rule(s)`, et un fichier qui ne nomme aucun bloc enregistré ni aucun tag valide journalise une ligne d'erreur et est ignoré.

## Conversions par piston

*artisanat, butin et commerce*

`<namespace>/piston_conversions/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Transforme un bloc en un autre quand un piston le pousse : le bloc se déplace d'une case et se pose sous sa nouvelle forme. Une entrée peut aussi transformer un objet lâché en un autre quand un bloc poussé se déplace dans son espace. Un fichier contient un objet ou une liste d'objets, chacun avec soit un `block`, soit un `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Clé                                       | Valeur                                            | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------------------- | ------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloc, ou objet avec `block` et `properties` | aucun  | Le bloc qu'une poussée convertit. Un id couvre toutes les variantes de ce bloc ; un objet avec `properties` ne couvre que les variantes ayant ces valeurs. Un bloc inconnu écrit une ligne dans le journal et ignore l'entrée. Un id 1.12.2 `namespace:name:meta` écrit un avertissement et couvre toutes les variantes du bloc. Donnez soit `block`, soit `item`, jamais les deux. |
| `item`                                    | id d'objet                                        | aucun  | L'objet lâché qu'une poussée convertit, sous la forme `namespace:name`, avec le NBT entre accolades après si besoin.                                                                                                                                                                                                                                                                |
| `becomes`                                 | id de bloc ou objet                               | aucun  | Obligatoire. Pour un `block`, le bloc obtenu, avec `[property=value,...]` si besoin ; les propriétés non nommées gardent les valeurs par défaut du bloc. Pour un `item`, un objet avec les clés `item` et `count` de [Conversions par explosion](#conversions-par-explosion).                                                                                                       |
| `minHarvestLevel`                         | nombre                                            | aucun  | Entrées `block` seulement. Le bloc poussé doit exiger au moins ce niveau de récolte.                                                                                                                                                                                                                                                                                                |
| `maxPerPush`                              | nombre                                            | `0`    | Le nombre maximal de conversions que fait cette entrée en une seule poussée. `0` n'a pas de limite.                                                                                                                                                                                                                                                                                 |
| `when`                                    | objet                                             | aucun  | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées là où le bloc poussé se pose.                                                                                                                                                                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude                                  | aucun  | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Une valeur vraie convertit ; `false` ou un échec laisse les choses telles quelles, et un échec écrit une ligne dans le journal.                                                                                                                                                                     |
| `requires`                                | liste de chaînes                                  | aucun  | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                                                                                                                                |

Les entrées `item` et les entrées avec `maxPerPush`, `when` ou un script ne tournent que sur le serveur, donc un client voit l'ancien bloc se déplacer, puis le nouveau une fois posé.

Seule une poussée convertit : un piston collant qui ramène un bloc le laisse tel quel. Une règle avec `properties` l'emporte sur une règle pour le bloc entier, et quand deux entrées nomment le même bloc ou la même variante, la dernière lue gagne. Quand deux entrées nomment le même objet, la première lue l'emporte. Les blocs que le piston casse au lieu de les déplacer, comme les fleurs, ne sont pas convertis, et un objet lâché ne se convertit que par une entrée `item`. Le bloc prend son nouvel aspect pendant son déplacement, et un monde sauvegardé au milieu d'une poussée garde le nouveau bloc. Sur un serveur dont les joueurs n'ont pas le pack, ils voient l'ancien bloc se déplacer, puis le nouveau une fois posé. Chaque rechargement repart de zéro, donc retirer un fichier arrête la conversion. Un chargement écrit `Loaded N piston conversion(s)`, où N compte chaque bloc entier et chaque variante de bloc couverte par les règles.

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
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Clé                                       | Type             | Défaut     | Ce qu'elle fait                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ---------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                    | id d'objet       | aucun      | L'objet lâché qui se convertit, sous la forme `namespace:name`, avec le NBT entre accolades après si besoin. Un objet inconnu écrit une ligne dans le journal qui nomme le fichier et l'id, et le fichier est ignoré. Obligatoire, sauf si `inputs` est donné.                                                           |
| `inputs`                                  | liste            | aucun      | `item_in_fluid` seulement, à la place de `item`. Objets avec `item`, `count` (`1`) et `consume` (`true` : les objets sont consommés ; `false` : ils doivent seulement être là). Tous doivent se trouver dans le même espace de bloc.                                                                                     |
| `fluid`                                   | nom de fluide    | aucun      | `item_in_fluid` seulement, obligatoire. Le fluide dans lequel l'objet doit se trouver : `water`, `lava`, le nom du fluide d'un autre mod ou l'id de son bloc. Le fluide stationnaire et le fluide courant comptent pareil. Un nom qui ne correspond à aucun fluide posable ignore le fichier.                            |
| `fluidConsume`                            | booléen          | `false`    | `item_in_fluid` seulement. `true` : le bloc de fluide est retiré par la conversion.                                                                                                                                                                                                                                      |
| `ticks`                                   | nombre           | `20` / `0` | Dans `item_in_fluid`, le nombre de ticks de jeu (20 par seconde) pendant lesquels l'objet doit rester dans le fluide ; en sortir recommence le compte. Dans `burn_conversions`, le temps pendant lequel l'objet doit subir des dégâts de feu avant de se convertir, `0` tout de suite ; il n'est pas blessé entre-temps. |
| `becomes`                                 | objet            | aucun      | Obligatoire. Ce en quoi l'objet se transforme, avec les clés ci-dessous.                                                                                                                                                                                                                                                 |
| `when`                                    | objet            | aucun      | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées là où l'objet se trouve.                                                                                                                                                                                                                              |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude | aucun      | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Le script voit l'objet lâché sous le nom `entity`. Une valeur vraie convertit ; `false` ou un échec le laisse tel quel, et un échec écrit une ligne dans le journal.                                                                     |
| `requires`                                | liste            | aucun      | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                                                                     |

| Clé de `becomes` | Type       | Défaut | Ce qu'elle fait                                                                                                                                          |
| ---------------- | ---------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`           | id d'objet | aucun  | Le résultat, sous la forme `namespace:name`, avec le NBT entre accolades après si besoin, comme `mod:sword{Tier:2}`. Facultatif avec `block` ou `fluid`. |
| `count`          | nombre     | `1`    | Combien de résultats donne chaque objet d'entrée, ou chaque jeu de `inputs`.                                                                             |
| `block`          | id de bloc | aucun  | `item_in_fluid` seulement. Le bloc qui prend la place du fluide d'origine. Non cumulable avec `fluid`.                                                   |
| `fluid`          | fluide     | aucun  | `item_in_fluid` seulement. Le fluide qui prend la place du fluide d'origine. Non cumulable avec `block`.                                                 |

Avec `block`, `fluid` ou `fluidConsume`, une seule conversion a lieu à la fois et prend un de chaque entrée, ou `count` de chaque dans `inputs`.

Chaque objet d'une pile lâchée se convertit : 16 sables avec `count` à 2 donnent 32 boules d'argile. Le résultat prend la place de l'objet lâché, et ce qui ne tient pas dans une pile se lâche à côté, en piles supplémentaires. Quand deux fichiers convertissent le même objet (dans le même fluide), le premier lu gagne.

Une conversion par le feu se produit à tout dégât de feu : lave, bloc de feu, fluide en flammes, ou objet déjà en feu. Le résultat ne brûle pas. Il reste dans la lave ou le feu sans dommage jusqu'à être ramassé ou disparu ; il reste indemne du feu même après une sauvegarde et un rechargement. Un objet que le feu ne peut pas blesser (un objet résistant au feu, comme l'équipement en netherite) ne se convertit jamais par le feu, car ni la lave ni un bloc de feu ne l'endommagent.

La lave détruit un objet en quelques ticks : un fichier `item_in_fluid` pour `lava` a donc besoin de `ticks` à `1`, d'un objet résistant au feu, ou d'une conversion par le feu à la place.

Le temps passé dans un fluide est sauvegardé avec l'objet. Les deux dossiers sont relus à chaque rechargement. Un chargement écrit `Loaded N item in fluid conversion(s)` et `Loaded N burn conversion(s)` pour chaque dossier qui en contient.

## Comportements de distributeur

*artisanat, butin et commerce*

`<namespace>/dispenser_behaviors/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Décide ce que fait un distributeur avec un objet. Un fichier contient un objet ou une liste d'objets, un par objet.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Clé                                       | Type             | Défaut                   | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | ---------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texte ou liste   | aucun                    | Les objets que gère le distributeur. Chacun est `namespace:name`, avec le NBT entre accolades après si besoin, ou `#` suivi d'un tag d'objets. `*` n'est pas accepté. Un objet inconnu écrit une ligne dans le journal.                                                                                                                               |
| `food`                                    | booléen          | `false`                  | `true` : seuls les objets alimentaires correspondent ; sans `item`, chaque objet alimentaire correspond.                                                                                                                                                                                                                                              |
| `action`                                  | texte            | aucun                    | L'une des actions ci-dessous. Une action inconnue écrit une ligne dans le journal qui nomme le fichier, et l'entrée est ignorée. Elle peut être omise quand il y a un script.                                                                                                                                                                         |
| `when`                                    | objet            | aucun                    | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées au distributeur. Quand il échoue, la règle suivante pour l'objet est essayée, puis le comportement que l'objet avait auparavant.                                                                                                                                                   |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude | aucun                    | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Le script voit `world`, `pos`, `facing` (un nom), `stack` et `rdpl`. Une valeur vraie signifie qu'il a géré l'objet et qu'il doit réduire lui-même la pile. `false` ou `null` exécute `action`. Un script en échec ne change rien et écrit une ligne dans le journal. |
| `block`                                   | id de bloc       | le bloc propre à l'objet | `place` seulement. Le bloc posé devant le distributeur, sous la forme `namespace:name`, avec `[property=value,...]` si besoin. Un bloc inconnu ignore l'entrée.                                                                                                                                                                                       |
| `entity`                                  | id d'entité      | aucun                    | `shoot` seulement, obligatoire. L'entité qui apparaît devant le distributeur. Un id inconnu, ou aucun, ignore l'entrée.                                                                                                                                                                                                                               |
| `speed`                                   | nombre           | `1.1`                    | `shoot` seulement. La vitesse à laquelle l'entité quitte le distributeur.                                                                                                                                                                                                                                                                             |
| `inaccuracy`                              | nombre           | `6.0`                    | `shoot` seulement. De combien le tir peut dévier de tout droit devant. `0` vole droit.                                                                                                                                                                                                                                                                |
| `requires`                                | liste            | aucun                    | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                                                                                                  |

| Action  | Ce que fait le distributeur                                                                                                                                                |
| ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Recrache un objet, comme le fait vanilla pour un objet sans comportement.                                                                                                  |
| `place` | Pose devant lui le bloc si cet endroit est remplaçable, comme l'air, et consomme un objet. Sinon il lâche l'objet.                                                         |
| `shoot` | Fait apparaître l'entité devant lui, en suivant le sens dans lequel le distributeur est tourné, et consomme un objet.                                                      |
| `fluid` | Pose devant lui le fluide que contient l'objet, comme un seau plein, et laisse le contenant vide dans la case. Sans fluide, ou sans endroit remplaçable, il lâche l'objet. |
| `none`  | Ne fait rien et garde la pile. Le distributeur joue son clic d'échec.                                                                                                      |

L'entrée remplace le comportement que l'objet avait, y compris celui d'un objet du pack. Quand deux entrées correspondent à la même pile, celle lue en dernier est essayée en premier. Une règle dont le script renvoie `false` ou `null` et n'a pas d'`action` passe à la règle suivante, puis au comportement que l'objet avait avant. Les règles se chargent au démarrage du serveur, et chaque chargement remet d'abord les comportements du jeu, donc retirer un fichier les rétablit. Un chargement écrit `Loaded N dispenser behavior(s)`.

## Conversions par explosion

*artisanat, butin et commerce*

`<namespace>/explosion_conversions/*.json`

Le nom du fichier n'apparaît que dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Transforme un bloc ou un objet lâché en un autre quand une explosion l'atteint. Un fichier contient un objet ou une liste d'objets, chacun avec soit un `block`, soit un `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Clé                                       | Type                                              | Défaut | Ce qu'elle fait                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | ------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloc, ou objet avec `block` et `properties` | aucun  | Un bloc que l'explosion casserait. Un id couvre toutes les variantes de ce bloc ; un objet avec `properties` ne couvre que les variantes ayant ces valeurs. Un bloc inconnu écrit une ligne dans le journal et ignore l'entrée. Donnez `block` ou `item`, jamais les deux.        |
| `item`                                    | id d'objet                                        | aucun  | Un objet lâché que l'explosion atteint, sous la forme `namespace:name`, avec le NBT entre accolades après si besoin. Un objet inconnu écrit une ligne dans le journal et ignore l'entrée.                                                                                         |
| `becomes`                                 | id de bloc ou objet                               | aucun  | Obligatoire. Pour un `block`, le bloc qui reste à sa place, sous la forme `namespace:name`, avec `[property=value,...]` si besoin. Pour un `item`, un objet avec les clés ci-dessous.                                                                                             |
| `chance`                                  | nombre                                            | `1.0`  | De 0 à 1. La chance que chaque bloc capturé ou chaque pile lâchée se convertisse.                                                                                                                                                                                                 |
| `when`                                    | objet                                             | aucun  | Les clés du [Quand](08-game-modes.md#quand) d'une carte, vérifiées au bloc ou à l'objet.                                                                                                                                                                                          |
| `script`, `scriptFile`, `args`, `include` | comme d'habitude                                  | aucun  | [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Une valeur vraie convertit ; `false` ou un échec laisse les choses telles quelles, et un échec écrit une ligne dans le journal. Le script d'une entrée d'objet voit l'objet sous le nom `entity`. |
| `requires`                                | liste                                             | aucun  | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme ailleurs.                                                                                                                                                                              |

| Clé de `becomes` | Type       | Défaut | Ce qu'elle fait                                                                           |
| ---------------- | ---------- | ------ | ----------------------------------------------------------------------------------------- |
| `item`           | id d'objet | aucun  | Le résultat, sous la forme `namespace:name`, avec le NBT entre accolades après si besoin. |
| `count`          | nombre     | `1`    | Combien de résultats donne chaque objet d'entrée.                                         |

Un bloc converti n'est ni cassé ni ne lâche rien : il devient le nouveau bloc à sa place. Une règle avec `properties` l'emporte sur une règle pour le bloc entier, et quand deux entrées nomment le même bloc ou la même variante, la dernière lue gagne. Un objet converti prend la place de l'objet lâché, et le souffle ne le blesse pas. Chaque objet d'une pile se convertit, et ce qui ne tient pas dans une pile se lâche à côté, en piles supplémentaires. Quand deux entrées nomment le même objet, la première lue gagne. Seules les explosions côté serveur convertissent. Chaque rechargement repart de zéro, donc retirer un fichier arrête la conversion. Un chargement écrit `Loaded N explosion conversion(s)`.

## Injections de butin

*artisanat, butin et commerce*

`data/<namespace>/loot_injections/*.json`

Un fichier placé ici ajoute des réserves aux tables de butin qui existent déjà, qu'elles viennent de vanilla ou d'un mod, sans les remplacer comme le fait un fichier de `loot_tables/`. Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'empilent. Une réserve injectée est ajoutée après les retraits de [Retrait de butin](#retrait-de-butin), si bien qu'un retrait ne la retire jamais.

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

| Clé          | Obligatoire                         | Valeur                     | Défaut | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                                               |
| ------------ | ----------------------------------- | -------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non                                 | liste de chaînes           | aucun  | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                                                              |
| `target`     | oui, sauf si `targetType` est donné | chaîne ou liste de chaînes | aucun  | Les tables auxquelles le fichier ajoute. Chaque mot est un id de table (un nom nu reçoit `minecraft:`), `@namespace` pour toutes les tables de cet espace de noms, ou `/regex/`, qui doit correspondre à `namespace:path` en entier                                                                                                                                           |
| `targetType` | oui, sauf si `target` est donné     | chaîne                     | aucun  | Restreint les tables par type : `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` et `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) ou `archaeology` (`archaeology/`). Avec `target` aussi, les deux doivent correspondre. Toute autre valeur ignore le fichier |
| `pools`      | oui                                 | liste d'objets de réserve  | aucun  | Réserves de butin ordinaires, écrites comme dans un fichier de `loot_tables/`. Chacune est ajoutée à chaque table visée par le fichier. Donnez à chaque réserve injectée son propre `name`, car une réserve dont le nom existe déjà dans la table est journalisée et ignorée                                                                                                  |
| `where`      | non                                 | objet                      | aucun  | `dimensions`, `environments`, `seasons`, `biomes` et `structures`. Ajouté comme condition à chaque réserve du fichier, pour qu'elle ne tire qu'à cet endroit. Absent, cela signifie partout                                                                                                                                                                                   |

Toute table de butin peut aussi utiliser la condition et la fonction de script propres à RDPL, dans un pool injecté ou ailleurs.

La condition `rdpl:script` prend les clés d'un [Quand](08-game-modes.md#quand) de carte et les clés de script, écrites directement dans la condition. Le joueur est le tueur, sinon le mob dont on récupère le butin est jugé, sinon la position. Une erreur compte comme faux.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

La condition `rdpl:standing` prend `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` et `dietCount`, vérifiées comme pour un verrou d'objet. Le joueur est le tueur, sinon le joueur pour qui la table est tirée, comme celui qui ouvre un coffre. Sans joueur, elle échoue.

La condition `rdpl:where` prend `dimensions`, `environments`, `seasons`, `biomes` et `structures`, et est vraie lorsque la position du butin lâché se trouve dans chacune des clés données. Sans position, une clé qui en demande une échoue, mais `dimensions` et `seasons` sont tout de même vérifiées.

La fonction `rdpl:script` exécute un script sur la pile lâchée. Elle voit `item`, `entity` (le mob butiné), `player` (le tueur), `pos` et `rdpl`. Une pile d'objets qu'elle renvoie remplace le butin ; `false`, `null` ou un échec le conserve. Elle demande `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Les deux prennent [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

- Mettre `lootInjections` à `false` dans la configuration de la catégorie `data` désactive le dossier. Les tables de butin sont des données serveur, donc le serveur seul suffit.
- Les clés `target` et `targetType` fonctionnent de la même façon dans [Retrait de butin](#retrait-de-butin).
- [Fonctions et conditions de butin ajoutées par RDPL](#fonctions-et-conditions-de-butin-ajoutées-par-rdpl) peuvent être utilisées dans une réserve injectée.

## Retrait de butin

*artisanat, butin et commerce*

`data/<namespace>/loot_removals/*.json`

Un fichier placé ici modifie une table de butin qui existe déjà, qu'elle vienne de vanilla ou d'un mod : il retire des entrées, change leur poids, leur quantité ou leur objet, ajuste un pool, ou vide la table, sans remplacer la table comme le fait un fichier de `data/<namespace>/loot_tables/`. Un fichier peut nommer plusieurs tables avec `target` et `targetType` (les mêmes clés que dans [Injections de butin](#injections-de-butin)), et plusieurs fichiers pour une même table s'appliquent tous.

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

| Clé          | Type                                                          | Rôle                                                                                                                                                                                                                                                   |
| ------------ | ------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | liste de chaînes                                              | Ids de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                       |
| `target`     | chaîne ou liste de chaînes                                    | Les tables que le fichier modifie : un id de table (un nom nu reçoit `minecraft:`), `@namespace` pour toutes les tables de cet espace de noms, ou `/regex/` qui doit correspondre à `namespace:path` en entier. Requis sauf si `targetType` est donné. |
| `targetType` | chaîne                                                        | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology` : seulement les tables de ce type. Avec `target` aussi, les deux doivent correspondre. Une autre valeur ignore le fichier.                                                    |
| `clear`      | booléen, défaut `false`                                       | `true` retire tous les pools. La table reste, vide, et toutes les autres clés sont ignorées. `false` : les pools sont gardés tels quels.                                                                                                               |
| `entries`    | tableau de `{pool, entry}` ou de `{pool, item ou entry, set}` | `{pool, entry}` retire l'entrée nommée `entry` du pool nommé `pool`. Un objet avec `set` modifie des entrées à la place, voir plus bas.                                                                                                                |
| `items`      | tableau d'identifiants d'objets ou d'objets filtres           | Retire chaque entrée de cet objet, dans tous les pools, y compris dans `alternatives`, `group` et `sequence`. Un objet filtre affine le test, voir plus bas.                                                                                           |
| `pools`      | tableau d'objets                                              | Modifie un pool sur place, voir plus bas.                                                                                                                                                                                                              |
| `replace`    | objet, id d'objet vers id d'objet                             | Chaque entrée de premier niveau qui donne le premier objet, dans tous les pools, donne le second à la place. Le poids, la qualité, les fonctions et les conditions restent.                                                                            |

Un objet `items` accepte ces clés, et une entrée qui n'en teste aucune est ignorée :

| Clé                    | Valeur                           | Ce qu'il teste                                                                                                                                                                          |
| ---------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id d'objet                       | L'objet est celui-ci                                                                                                                                                                    |
| `enchanted`, `damaged` | booléen                          | La pile est, ou n'est pas, enchantée ou endommagée                                                                                                                                      |
| `nbt` ou `component`   | objet ou chaîne NBT              | La pile porte ces balises, par correspondance partielle du NBT. `component` est un alias de `nbt` : les deux clés ont le même sens sur cette version, et en donner deux ignore l'entrée |
| `allOf`, `anyOf`       | liste non vide de formes d'objet | Toutes, ou au moins une, des formes correspondent. Une forme est un id d'objet ou un objet avec ces clés                                                                                |
| `not`                  | une forme d'objet                | La forme ne correspond pas                                                                                                                                                              |

Un objet `entries` avec `set` modifie les entrées trouvées et n'en retire aucune. Il lui faut exactement un de `item` (chaque entrée d'objet de cet objet) ou `entry` (l'entrée de ce nom), et `pool` est facultatif : absent, il vise tous les pools :

| Clé (dans `set`) | Valeur                               | Ce qu'elle fait                                                                                                                                       |
| ---------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`         | nombre entier, de 0 à 1000000        | Le poids de l'entrée                                                                                                                                  |
| `quality`        | nombre entier, de -1000000 à 1000000 | La qualité de l'entrée                                                                                                                                |
| `count`          | nombre ou `{min, max}`               | Une fonction `set_count` ajoutée après les fonctions propres de l'entrée. Une entrée qui n'est pas une entrée d'objet l'ignore, avec un avertissement |

Un objet `pools` demande `pool` et au moins une des autres clés :

| Clé          | Valeur                       | Ce qu'elle fait                                                                              |
| ------------ | ---------------------------- | -------------------------------------------------------------------------------------------- |
| `pool`       | nom du pool                  | Le pool à modifier, trouvé comme le fait `entries`                                           |
| `rolls`      | nombre ou `{min, max}`       | Remplace les tirages du pool                                                                 |
| `bonusRolls` | nombre ou `{min, max}`       | Remplace les tirages bonus du pool                                                           |
| `conditions` | liste de conditions de butin | Remplace toutes les conditions du pool, donc `[]` n'en laisse aucune                         |
| `functions`  | liste de fonctions de butin  | Ajoutées aux fonctions propres du pool, après les fonctions de chaque entrée d'objet du pool |

- `pool` correspond d'abord au nom d'un pool. Si aucun pool ne porte ce nom, `main` désigne le premier pool et `pool<N>` le pool d'index N, en comptant à partir de 0.
- Les entrées n'ont pas de nom, donc `entry` correspond à ce que donne une entrée : un id d'objet, un id de tag ou un id de table de butin. Un pack qui nomme une entrée par un `entryName` personnalisé doit utiliser l'id de l'objet à la place.
- Un id simple dans `items` ignore les fonctions d'une entrée, donc il retire l'entrée quels que soient la quantité, les dégâts ou le NBT qu'elle aurait donnés. Un objet `items` qui teste `enchanted`, `damaged` ou `nbt` ne peut être jugé que sur la pile qu'une table tire : il retire donc les piles correspondantes de ce que donne la table, au lieu de retirer l'entrée. Une entrée `tag` qui donnerait l'objet reste, donc nommez le tag dans `entry`.
- `replace` garde les fonctions de chaque entrée.
- Dans un même fichier, l'ordre est : retraits `entries`, `items`, `replace`, `entries` avec `set`, puis `pools`.
- Une entrée `alternatives`, `group` ou `sequence` qui reste sans enfant est retirée aussi.
- Les retraits s'exécutent avant `loot_injections`, donc un pool injecté n'est jamais retiré. Un mod qui ajoute à la table après RDPL garde ce qu'il a ajouté.
- Un pool, une entrée ou un objet qui ne correspond à rien produit un avertissement dans `rdpl.log`, pour qu'un pack continue de fonctionner quand un mod est retiré.
- Mettre `lootRemovals` à `false` dans la configuration les désactive. Les tables de butin sont des données serveur, donc le serveur seul suffit.
- Une table ne peut pas retirer ce qu'un mob laisse tomber de son équipement (l'arc ou l'épée d'un squelette) ; [Butin des mobs](#butin-des-mobs) retire par objet, quelle qu'en soit la source.

## Fonctions et conditions de butin ajoutées par RDPL

*artisanat, butin et commerce*

En plus des fonctions et conditions de butin propres à vanilla, RDPL en fournit deux de plus, utilisables dans une table de `data/<namespace>/loot_tables/` ou dans un pool d'un fichier `loot_injections/` ou `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Nom                         | Clé                                            | Valeur                              | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------- | ---------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                                      | objet d'id d'infobulle vers booléen | Une fonction de butin. `true` montre cette partie de l'infobulle de l'objet, `false` la cache, en changeant les `HideFlags` de l'objet. Les ids sont `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` et `minecraft:jukebox_playable`, qui partagent un seul indicateur. Un autre id est ignoré, avec un avertissement |
| `slots`                     | objet de nom d'emplacement vers filtre d'objet | objet                               | Un membre du `predicate` d'une condition `entity_properties`. Vrai quand, pour chaque nom d'emplacement donné, au moins un emplacement de ce nom contient un objet qui correspond au filtre. Un nom d'emplacement inconnu ou non pris en charge fait échouer la lecture de la table                                                                                                                                                                                                               |

## Aliments de reproduction

*créatures et dangers*

`<namespace>/breeding/*.json`

Le nom du fichier vous appartient, seul le dossier est lu, et plusieurs fichiers se cumulent.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Clé          | Requis | Valeur                        | Défaut | Rôle                                                                        |
| ------------ | ------ | ----------------------------- | ------ | --------------------------------------------------------------------------- |
| `entity`     | oui    | identifiant d'entité          | aucun  | L'animal, par son identifiant exact. Les sous-classes ne sont pas reconnues |
| `items`      | oui    | liste d'identifiants d'objets | aucun  | Les aliments                                                                |
| `temptSpeed` | non    | nombre                        | `1.0`  | La vitesse à laquelle l'animal suit un joueur qui tient l'un de ces objets  |

Ceux-ci s'ajoutent à ce que l'animal accepte déjà. Ils le nourrissent comme sa propre nourriture : un clic droit rend un adulte amoureux et accélère un bébé. Chevaux, ânes, mulets et lamas doivent être apprivoisés et adultes, comme pour une carotte dorée, et l'aliment ne soigne ni ne fait grandir un poulain. Un animal qui suit déjà sa propre nourriture suit aussi un joueur qui tient ces objets, à `temptSpeed` ; les autres ne se mettent pas à suivre. Un animal d'un autre mod fonctionne par son identifiant, sauf si sa propre classe choisit elle-même sa nourriture.

## Butin des mobs

*artisanat, butin et commerce*

`<namespace>/mob_drops/*.json`

Un fichier ici modifie ce que les mobs nommés lâchent à leur mort : il retire des objets des butins, quelle qu'en soit l'origine (la table de butin ou l'équipement porté et tenu), et ajoute des piles, éventuellement selon ce que tient le tueur ou les dégâts qui ont tué le mob. Il fonctionne sur tout mob, vanilla ou venu d'un autre mod, ce que ne peut pas faire le `dropChance` d'une variante d'entité. Plusieurs fichiers se cumulent. Tous les retraits passent d'abord, puis chaque ajout dans l'ordre des fichiers, de sorte qu'une vérification `unlessDropped` voit les ajouts qui la précèdent.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Un fichier peut remplacer un butin par un autre, et un ajout peut dépendre d'un butin déjà présent, donner de l'expérience, ou tester la Chance du tueur :

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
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

| Clé                                                                                                            | Requis                    | Valeur                                                  | Défaut  | Rôle                                                                                                                                                                                                                                                                                        |
| -------------------------------------------------------------------------------------------------------------- | ------------------------- | ------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | oui                       | liste d'identifiants d'entités ou de catégories         |         | Les mobs concernés par le fichier, par identifiant de registre ou par catégorie (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                                    |
| `strip`                                                                                                        | non                       | liste d'identifiants d'objets ou `#tag`                 | aucun   | Retiré des butins de ces mobs                                                                                                                                                                                                                                                               |
| `stripTagged`                                                                                                  | non                       | booléen                                                 | `false` | `true` : une pile portant du NBT autre que les dégâts (enchantée, nommée) est retirée des butins, comme le fait `strip`. `false` : elle est conservée                                                                                                                                       |
| `except`                                                                                                       | non                       | liste de noms d'entités, de types, d'équipes ou de tags | aucun   | Mobs que le fichier laisse de côté même si `entities` les nomme, sous les mêmes formes                                                                                                                                                                                                      |
| `requires`                                                                                                     | non                       | liste de chaînes                                        | aucun   | Identifiants de mods, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                   |
| `includeVariants`                                                                                              | non                       | booléen                                                 | `false` | `true` : une variante d'entité compte aussi comme l'entité dont elle dérive, si bien qu'une variante de `minecraft:zombie` reprend la règle listée pour le zombie. `false` : seul l'identifiant exact compte                                                                                |
| `replace`                                                                                                      | non                       | objet, identifiant d'objet vers identifiant d'objet     | aucun   | Chaque butin du premier objet devient le second, en gardant sa quantité mais pas le NBT de l'ancienne pile. S'exécute après `strip` et avant `adds`. Un fichier avec `replace` seul est valide                                                                                              |
| `when`                                                                                                         | non                       | objet                                                   | aucun   | Juge le mob sur place : les clés de monde comme pour `where`, plus `script`, qui voit le mob comme `entity`. Les clés qui demandent un joueur, comme `advancement` ou un statut, ne sont pas vérifiées pour un mob. Un mob qui échoue est ignoré par le fichier                             |
| `ranks`                                                                                                        | non                       | liste de noms de rangs                                  | tous    | Le fichier ne s'applique qu'à un mob d'un de ces [rangs](05-creatures-and-hazards.md#rangs-de-mobs). Absent, cela signifie tout mob, classé ou non                                                                                                                                          |
| `where`                                                                                                        | non                       | objet                                                   | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, vérifiés au niveau du mob. Absent, cela signifie partout. Permis aussi dans un ajout                                                                                                                                     |
| `adds`                                                                                                         | non                       | liste d'objets                                          | aucun   | Piles ajoutées aux butins                                                                                                                                                                                                                                                                   |
| `adds[].item`                                                                                                  | oui, sauf si `experience` | identifiant d'objet                                     |         | Ce qui est ajouté                                                                                                                                                                                                                                                                           |
| `adds[].count`                                                                                                 | non                       | nombre entier, ou `{min, max}`                          | `1`     | Taille de la pile                                                                                                                                                                                                                                                                           |
| `adds[].chance`                                                                                                | non                       | nombre de 0 à 1                                         | `1.0`   | Tiré une fois par mise à mort                                                                                                                                                                                                                                                               |
| `adds[].killerHolds`                                                                                           | non                       | liste d'identifiants d'objets ou `#tag`                 | aucun   | La main principale du tueur tient l'un de ces objets                                                                                                                                                                                                                                        |
| `adds[].damageTypes`                                                                                           | non                       | liste d'identifiants de types de dégâts                 | aucun   | Les dégâts mortels sont l'un de ceux-ci. Un nom sans espace de noms signifie `minecraft:`, donc `fireworks` désigne les dégâts de feu d'artifice, et les types de dégâts des mods correspondent aussi                                                                                       |
| `adds[].requireAll`                                                                                            | non                       | booléen                                                 | `false` | `true` : chaque élément donné doit être vérifié. `false` : `killerHolds` ou `damageTypes` suffit. Sans l'un ni l'autre, l'ajout s'applique toujours                                                                                                                                         |
| `adds[].unlessDropped`                                                                                         | non                       | liste d'identifiants d'objets ou `#tag`                 | aucun   | Saute l'ajout quand les butins, ajouts précédents compris, en contiennent déjà un de ceux-ci                                                                                                                                                                                                |
| `adds[].killerWears`                                                                                           | non                       | liste d'identifiants d'objets ou `#tag`                 | aucun   | Le tueur, un joueur, porte l'un de ceux-ci dans un emplacement d'armure ou un emplacement Curios. S'ajoute à `killerHolds` : les deux doivent être remplis                                                                                                                                  |
| `adds[].advancement`                                                                                           | non                       | `namespace:path`                                        | aucun   | L'ajout ne s'applique que lorsqu'un joueur a tué le mob et possède ce progrès                                                                                                                                                                                                               |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non                       | comme dans un verrou de recette                         | aucun   | Le statut que le joueur tueur doit avoir, vérifié comme pour un verrou de recette. Un meurtre commis par autre chose qu'un joueur n'en rencontre jamais                                                                                                                                     |
| `adds[].ifDropped`                                                                                             | non                       | liste d'identifiants d'objets                           | aucun   | L'ajout ne s'applique que si les butins, ajouts précédents compris, en contiennent au moins un de ceux-ci                                                                                                                                                                                   |
| `adds[].experience`                                                                                            | non                       | nombre ou `bas-haut`                                    | aucun   | Orbes d'expérience qui apparaissent au mob quand l'ajout s'applique, tirés uniformément dans l'intervalle. Sans `item`, l'ajout ne donne que l'expérience. `chance`, les conditions de mise à mort et `runs` s'appliquent comme pour un objet. `count` et `looting` ne changent que l'objet |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | non                       | flottant                                                | aucun   | L'attribut Chance du joueur tueur doit être au moins, ou au plus, cette valeur. Un meurtre commis par autre chose qu'un joueur n'en rencontre jamais                                                                                                                                        |
| `adds[].runs`                                                                                                  | non                       | identifiant de fonction                                 | aucun   | Une fonction exécutée à chaque fois que l'ajout s'applique, en tant que joueur tueur, ou à la position du mob quand aucun joueur ne l'a tué                                                                                                                                                 |
| `adds[].script`                                                                                                | non                       | texte                                                   | aucun   | Texte de script en ligne à la place de `adds[].scriptFile`, jamais les deux. Il voit `entity`, le mob, avec `drops` à côté. Renvoyer `"cancel"` efface les drops du mob                                                                                                                     |
| `adds[].scriptFile`                                                                                            | non                       | `scripts/<name>.js`                                     | aucun   | Un fichier de script exécuté comme `adds[].script`, à la place de celui-ci                                                                                                                                                                                                                  |
| `adds[].args`                                                                                                  | non                       | objet                                                   | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                    |
| `adds[].include`                                                                                               | non                       | `scripts/<name>.js` ou une liste de ces chemins         | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                      |
| `adds[].looting`                                                                                               | non                       | int                                                     | `0`     | Objets supplémentaires ajoutés pour chaque niveau de Pillage sur l'arme du tueur                                                                                                                                                                                                            |
| `adds[].playerOnly`                                                                                            | non                       | booléen                                                 | `false` | `true` : l'ajout ne s'applique que lorsqu'un joueur a tué le mob, si bien qu'une mort par `/kill`, le feu ou un autre mob n'ajoute rien                                                                                                                                                     |

Les mobs ne lâchent leur équipement porté et tenu que si un joueur les a tués ou si la chance de drop de l'objet dépasse 1, donc un retrait d'équipement ne se voit que sur une telle mise à mort. `mobDrops` dans la catégorie `data` de la configuration désactive le dossier. Les drops sont des données serveur, donc le serveur seul suffit.

Un fichier peut aussi porter un `script` ou un `scriptFile` qui lui est propre, exécuté après les retraits et les ajouts. Un script qui renvoie `"cancel"` efface tous les butins de ce mob. Tout le contrat du script est décrit dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

## Butin des joueurs

*artisanat, butin et commerce*

`<namespace>/player_loot/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Le jeu ne donne aucune table de butin propre aux joueurs : à la mort, seul l'inventaire tombe, et aucun nom de table ne pourrait être surchargé par un pack. RDPL en ajoute une, tirée à la mort d'un joueur :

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
| `table`               | non, avec un script | nom de table                                    |         | La table de butin tirée à la mort d'un joueur                                                                                                                                                 |
| `mode`                | non                 | `add` ou `replace`                              | `add`   | Indique si les objets de la table s'ajoutent à l'inventaire ou prennent sa place                                                                                                              |
| `rollOnKeepInventory` | non                 | booléen                                         | `false` | Indique si la table est tirée lors d'une mort où l'inventaire a été conservé. `true` : elle l'est. `false` : elle ne l'est pas                                                                |
| `script`              | non                 | texte                                           | aucun   | Texte de script en ligne à la place de `scriptFile`, jamais les deux. Il voit le joueur mourant comme `entity`, avec `drops` à côté. Renvoyer `"cancel"` efface les drops de cette mort       |
| `scriptFile`          | non                 | `scripts/<name>.js`                             | aucun   | Un fichier de script exécuté comme `script`, à la place de celui-ci                                                                                                                           |
| `args`                | non                 | objet                                           | aucun   | Les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                      |
| `include`             | non                 | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                        |
| `when`                | non                 | objet                                           | aucun   | Juge le joueur mourant : les mêmes clés que le `when` d'une carte, plus `script`, qui voit le joueur mourant comme `player`. Retient l'entrée quand il échoue                                 |
| `dropLoose`           | non                 | booléen                                         | `false` | Indique si les objets sont posés directement au sol au lieu de rejoindre les butins de mort. `true` : elles sont posées au sol. `false` : elles rejoignent les butins de mort                 |
| `where`               | non                 | objet                                           | aucun   | `dimensions`, `environments`, `seasons`, `biomes` et `structures`, comme pour la condition `rdpl:where` ci-dessous, vérifiés à l'endroit où le joueur est mort. Absent, cela signifie partout |

`add` lâche les objets de la table en plus de l'inventaire, ce qui convient aux primes de chasse. `replace` écarte l'inventaire et ne lâche que ce que tire la table, mais ne retire jamais un objet [lié à l'âme](#objets-liés-à-lâme).

Avec `rollOnKeepInventory` à `false`, les morts sous `keepInventory` (et les morts en spectateur, qui conservent toujours l'inventaire) ne tirent rien. L'activer garde les morts coûteuses dans les mondes où l'inventaire est conservé.

Plusieurs fichiers s'empilent, chacun évalué selon ses propres termes. Si une entrée applicable est `replace`, l'inventaire est vidé une seule fois avant le tirage : une entrée `add` à ses côtés est donc tout de même prise en compte.

La table est une table de butin ordinaire recherchée par son nom : elle peut se trouver dans le pack à `loot_tables/entities/player.json`, être n'importe quelle table vanilla ou de mod, et être atteinte par `loot_injections`. Contexte de butin : le joueur qui meurt est l'entité dépouillée, le tueur (s'il y en a un) est le joueur qui tue, et la source de dégâts est renseignée : `killed_by_player`, `entity_properties`, `random_chance_with_looting` et le reste se comportent donc normalement.

Une fonction de butin est propre à RDPL, utilisable dans toute table ayant une entité dépouillée : `rdpl:killed_name` nomme l'objet lâché d'après la victime. `format` façonne le nom affiché (`%s` désigne la victime, par défaut simplement le nom), et `tag` écrit à la place le nom brut dans une clé de chaîne NBT pour les objets qui la lisent eux-mêmes.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Mods de tombes.** Les objets tirés rejoignent les butins de mort ordinaires avant qu'un mod de tombes ne les lise : ils finissent donc dans la tombe avec tout le reste (`replace` met le contenu de la table dans la tombe à la place de l'inventaire). Aucune configuration requise.

`dropLoose` contourne entièrement la liste des butins : les objets sont placés directement dans le monde, de sorte que les mods de tombes ne les voient jamais ; l'inventaire va dans la tombe, les objets de la table gisent au sol pour le tueur. Utilisez-le pour des dépouilles qui reviennent au tueur plutôt qu'à la tombe de la victime. Sans mod de tombes, il ne change presque rien. Précaution : les objets existent avant que quoi que ce soit en aval puisse annuler les butins, donc les entrées qui ne doivent pas survivre à une mort annulée doivent le laisser désactivé.

Une entrée de script s'exécute après sa table, si elle en a une, et un script qui renvoie `"cancel"` efface les drops de cette mort, comme pour un drop de mob. Tout le contrat de script se trouve dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

Mettez `playerLoot` à `false` dans la catégorie `data` de la configuration pour désactiver entièrement le dossier.

## Objets liés à l'âme

*artisanat, butin et commerce*

`<namespace>/soulbound/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier crée une marque : on y met exactement un de `enchantment`, `items` ou `nbt`, et un fichier sans aucun de ces trois, ou avec plusieurs, est consigné dans le journal et ignoré. Une pile marquée reste avec le joueur à la mort et à la réapparition, selon les clés ci-dessous.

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

| Clé                                                                         | Requis         | Valeur                          | Défaut                                             | Rôle                                                                                                                                                                                                                                                                                                      |
| --------------------------------------------------------------------------- | -------------- | ------------------------------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | un parmi trois | identifiant d'enchantement      |                                                    | Tout enchantement enregistré : un du pack, de vanilla ou d'un autre mod. Une pile portant l'enchantement au niveau 1 ou plus est marquée. Un identifiant inconnu est consigné une fois et le fichier ignoré à l'usage                                                                                     |
| `items`                                                                     | un parmi trois | liste d'identifiants d'objets   |                                                    | Marque ces objets quelles que soient leurs balises. Sur 1.12.2, un identifiant accepte `:meta` ou `:*` après lui, comme dans `tooltips` ; sur les versions modernes, l'identifiant nu                                                                                                                     |
| `nbt`                                                                       | un parmi trois | nom de balise                   |                                                    | Marque une pile dont la balise racine propre (données personnalisées sur 1.21 et après) contient ce booléen à vrai                                                                                                                                                                                        |
| `loseChance`                                                                | non            | 0 à 1                           | `0`                                                | Chance par mort que la marque disparaisse : un niveau pour `enchantment` (le dernier niveau retire l'enchantement), l'indicateur pour `nbt`. Les marques `items` ne se perdent pas, la clé y est donc ignorée avec une ligne de journal. 0 jamais, 1 toujours, rien entre les deux n'est arrondi          |
| `rollOnKeepInventory`                                                       | non            | booléen                         | `false`                                            | Si la chance est tirée lors d'une mort qui a conservé l'inventaire (règle keepInventory ou spectateur). `true` : elle l'est. `false` : elle ne l'est pas. Même nom et même défaut que `player_loot`                                                                                                       |
| `graves`                                                                    | non            | `player` ou `grave`             | `player`                                           | `player` : l'objet sort au début de la mort, donc aucun mod de tombes ni la liste des butins ne le voit. `grave` : il voyage avec les butins ; un mod de tombes qui le prend le garde, sinon il revient au joueur à la réapparition                                                                       |
| `loseFirst`                                                                 | non            | booléen                         | `false`                                            | `false` : l'objet revient cette mort et réapparaît sans la marque perdue. `true` : le tirage passe en premier, et un objet qui perd toute sa marque tombe comme les autres                                                                                                                                |
| `keepVanishing`                                                             | non            | booléen                         | `false`                                            | `false` : un objet avec la malédiction de disparition disparaît toujours, comme dans vanilla. `true` : la marque l'emporte                                                                                                                                                                                |
| `baubles`                                                                   | non            | boolean                         | `false`                                            | `true` : un objet marqué porté dans un emplacement Curios est lui aussi conservé, et revient au même emplacement à la réapparition si celui-ci est libre. Sur cette version, les emplacements sont des emplacements Curios, que la 1.12.2 appelle Baubles. Demande Curios ; sans lui, la clé ne fait rien |
| `tooltip`                                                                   | non            | clé de langue ou texte brut     | `rdpl.tooltip.soulbound` (affiche « Lié à l'âme ») | La ligne affichée. Une chaîne vide n'en affiche aucune. Une clé de langue quand un fichier de langue chargé la possède, sinon du texte brut, comme `tooltips`                                                                                                                                             |
| `advancement`                                                               | non            | `namespace:path`                | aucun                                              | Le progrès que le joueur mourant doit avoir pour que cette marque garde quoi que ce soit. Sans lui, la marque ne s'applique pas à ce joueur                                                                                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | non            | comme dans un verrou de recette | aucun                                              | Le statut que le joueur mourant doit avoir pour que cette marque garde quoi que ce soit, vérifié comme pour un verrou de recette. `tag` accepte un nom ou une liste. Une marque qui ne s'applique pas au joueur ne marque rien lors de cette mort                                                         |

Une pile qui correspond à plusieurs entrées est marquée dès que l'une d'elles correspond. `graves` vaut `player` si une entrée correspondante le dit, chaque entrée `enchantment` ou `nbt` correspondante tire sa propre chance, et chaque `tooltip` distinct et non vide affiche une ligne.

**À la mort.** Un objet marqué sort de l'inventaire dès que la mort commence, avant que tout autre mod ou la liste des butins ne le lise. En mode `player`, il reste hors des butins, donc aucun mod de tombes ne le voit, et revient au joueur à la réapparition. En mode `grave`, il voyage avec les butins : un mod de tombes qui le prend le garde, sinon il revient à la réapparition. Si un autre mod annule la mort, comme le fait un effet de type totem, tout objet sorti retourne dans l'inventaire.

**keepInventory et spectateur.** Vanilla conserve tout l'inventaire lors de ces morts, donc rien n'est sorti. La chance n'est tirée que si `rollOnKeepInventory` est vrai, la même règle que suit `player_loot`.

**Remplacement.** Une table de `player_loot` en mode `replace` ne retire jamais un objet lié à l'âme.

**Disparition.** Vanilla détruit un objet porteur de la malédiction de disparition avant que les butins n'existent, donc un objet avec cette malédiction et `keepVanishing` vrai prend toujours le mode `player`. Avec `keepVanishing` à faux, il disparaît comme dans vanilla.

**Ce qu'elle n'atteint pas.** Seul l'inventaire vanilla est lu. Les objets dans les emplacements Curios et ceux des autres mods ne sont pas atteints.

**Configuration.** Réglez `soulbound` de la catégorie `data` de la configuration sur `false` pour désactiver la fonction : aucun fichier n'est lu, aucun objet n'est conservé et aucune infobulle n'est dessinée. Le marquage fonctionne avec un serveur seul et des clients vanilla. L'infobulle est désactivée quand `vanillaClients` vaut `true`, et elle nécessite le mod côté client.

## Variété alimentaire

*artisanat, butin et commerce*

`<namespace>/diets/*.json`

Le nom du fichier est libre, seul le dossier est lu, et un seul fichier compte : s'il y en a plusieurs, le premier chargé est utilisé, les autres sont consignés dans le journal et ignorés.

Normalement, un aliment nourrit pareil, quel que soit le nombre de fois où on le mange. Un fichier ici fait qu'un aliment déjà présent parmi les derniers repas d'un joueur nourrit moins, et qu'un régime varié nourrit plus. Sans fichier, rien ne change et rien n'est suivi.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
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
| `groups`      | non    | liste de textes                                 | aucun   | Identifiants d'objets ou étiquettes d'objets précédées de `#` ; un aliment correspondant compte comme cette entrée, donc une étiquette vaut un aliment ; la première l'emporte                                                                                                                                                                                                                                                                                                                 |
| `exempt`      | non    | liste de textes                                 | aucun   | Identifiants d'objets ou étiquettes d'objets précédées de `#` ; un aliment qui correspond à une entrée est laissé tranquille : il n'est ni mémorisé ni compté, et son gain n'est jamais modifié. Prime sur `groups`                                                                                                                                                                                                                                                                            |
| `effects`     | non    | liste d'objets                                  | aucun   | Dans un objet `variety` : effets de potion donnés après chaque repas tant que ce palier est le plus haut atteint par le joueur. Chacun a `potion`, `duration` en ticks (défaut `1200`), `amplifier`, `ambient` et `showParticles` (défaut `false`)                                                                                                                                                                                                                                             |
| `runs`        | non    | id de fonction                                  | aucun   | Dans un objet `variety` : une fonction exécutée en tant que le joueur au repas qui le fait monter dans ce palier depuis en dessous, une fois par franchissement                                                                                                                                                                                                                                                                                                                                |
| `script`      | non    | texte                                           | aucun   | Dans un objet `variety` : texte de script en ligne, exécuté avec `runs` au même repas, une fois par franchissement. Jamais avec `scriptFile` dans le même palier                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`  | non    | `scripts/<name>.js`                             | aucun   | Dans un objet `variety` : un fichier de script exécuté comme `script`                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `args`        | non    | objet                                           | aucun   | Dans un objet `variety` : les valeurs que le script lit comme `args`. Une valeur qui n'est pas un objet est journalisée et ignorée                                                                                                                                                                                                                                                                                                                                                             |
| `include`     | non    | `scripts/<name>.js` ou une liste de ces chemins | aucun   | Dans un objet `variety` : fichiers de script exécutés d'abord, dans la même portée que le script                                                                                                                                                                                                                                                                                                                                                                                               |
| `keepOnDeath` | non    | objet                                           | aucun   | À la réapparition après une mort, le nouveau joueur reprend la faim et la saturation de l'ancien, chacune bornée par la plage `hunger` ou `saturation`, une paire `[min, max]` comprise entre 0 et 20, `[0, 20]` par défaut. Sans cette clé, la remise à zéro de vanilla reste en place. Un fichier qui ne contient que cette clé n'est pas un fichier de régime : il ne fixe aucun régime et ne compte pas comme le fichier de régime unique. Le premier fichier qui définit la clé l'emporte |
| `tooltip`     | non    | booléen                                         | `false` | `true` : chaque aliment affiche une ligne de plus dans son infobulle, indiquant si le joueur l'a déjà mangé, ne l'a jamais mangé, ou si l'aliment ne compte pas. Le pack doit aussi être installé côté client. `false` : les infobulles des aliments restent telles quelles                                                                                                                                                                                                                    |
| `messages`    | non    | objet                                           | —       | Barre d'action après un repas : `repeat` si le multiplicateur de répétition est sous 1, `variety` s'il est au-dessus ; texte, clé ou `""` ; défaut `rdpl.diet.*`                                                                                                                                                                                                                                                                                                                               |

Une valeur incorrecte consigne une erreur avec le nom du fichier, et ce fichier est ignoré. Une potion qui n'existe pas est ignorée au moment de donner l'effet. `runs` se déclenche de nouveau si des repas sortent de la mémoire, que le joueur retombe sous le palier puis y remonte. Une entrée `exempt` qui ne correspond à rien consigne un avertissement avec le nom du fichier et de l'entrée, et seule cette entrée est ignorée ; le reste du fichier est chargé.

Partout où une condition d'équipe ou de score est lue, comme le `when` d'une carte, un passage ou une récompense de cœurs gagnés, `dietAtLeast` (entier ≥ 1) fonctionne à côté : elle est vraie tant que les repas mémorisés du joueur comptent au moins autant d'aliments différents, `groups` appliqués. Ajoutez `"dietCount": "lifetime"` à côté pour compter chaque aliment différent que le joueur a déjà mangé, au lieu des seuls repas mémorisés ; `"dietCount": "memory"` est le défaut et l'ancien comportement. Sans fichier de Variété alimentaire, elle n'est jamais remplie et le journal consigne une erreur.

Quand un joueur finit de manger, la faim et la saturation que l'aliment a réellement rendues (après le plafond propre à vanilla) sont multipliées par un seul nombre : l'entrée de `repeat` selon le nombre de fois où l'aliment figure déjà parmi les repas retenus (aucune fois, c'est la 1re entrée), multipliée par le palier de `variety` ayant le plus grand `distinct` atteint, où qu'il se trouve dans le fichier. `distinct` compte les aliments différents parmi les repas retenus, celui-ci compris, une fois la liste ramenée à `memory`. Le gain de faim est arrondi à des demi-cuisses entières et le nouveau niveau de faim reste entre 0 et 20 ; la saturation est mise à l'échelle de la même façon et ne dépasse jamais le nouveau niveau de faim. Avec l'exemple ci-dessus, une deuxième pomme d'affilée rend moitié moins, et le quatrième aliment différent en mémoire rend 1,25 fois plus.

Tout aliment compte, de vanilla, d'un mod ou d'un pack, y compris celui défini par `overrides`. Un aliment qui donne 1 point de faim ou plus est toujours retenu, même quand le joueur est déjà rassasié et que rien n'est rendu, donc une pomme dorée mangée à faim pleine compte. Un aliment qui ne donne aucun point de faim ne compte que si le repas fait monter la faim ou la saturation ; les potions et le lait ne comptent jamais. Le gâteau et tout ce qui ne se mange pas en utilisant un objet ne sont pas couverts. Les repas sont conservés par joueur et survivent à la mort et aux redémarrages.

Outre les repas mémorisés, chaque joueur a une liste à vie : chaque aliment différent qu'il a déjà mangé, avec `groups` et `exempt` appliqués, jamais réduite par `memory`. Elle survit à la mort et aux redémarrages. Un joueur dont la sauvegarde précède la liste la reçoit remplie une seule fois, à partir de ses repas mémorisés. La liste n'est lue que là où un pack le demande avec `dietCount` `lifetime`, dans une récompense ou une perte de cœurs et dans tout `dietAtLeast` ; `repeat` et `variety` utilisent toujours les repas mémorisés.

## Villageois et échanges

*artisanat, butin et commerce*

`<namespace>/villagers/*.json`

Le chemin du fichier est le nom de registre de la profession : `mypack/villagers/jeweller.json` enregistre donc `mypack:jeweller`, qu'un échange nomme ensuite dans `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Clé         | Requis | Valeur      | Défaut | Rôle                                                                                                                                                                                                                                                                                                         |
| ----------- | ------ | ----------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `jobSite`   | non    | nom de bloc | aucun  | Le bloc qu'un villageois revendique pour adopter cette profession, comme la table de forge fait un forgeron d'outils. Sans lui, aucun bloc ne distribue la profession : comme sur 1.12.2, un villageois généré ou né l'obtient au hasard, la garde, et sans bloc où travailler ne regarnit jamais ses stocks |
| `workSound` | non    | nom de son  | aucun  | Ce qu'il joue en travaillant à ce bloc                                                                                                                                                                                                                                                                       |

Les carrières sont une idée de 1.12.2 que le jeu n'a plus : une profession est un seul ensemble d'échanges, donc un pack qui avait deux carrières fournit deux fichiers de villageois. L'apparence du villageois est une texture ordinaire, fournie à `assets/<namespace>/textures/entity/villager/profession/<name>.png` et `textures/entity/zombie_villager/profession/<name>.png`, exactement là où le jeu range les siennes. Un échange qui nomme une profession vanilla 1.12.2 avec sa `career`, comme `minecraft:smith` avec `armor`, va à la profession en laquelle cette carrière s'est transformée, ici `minecraft:armorer`. Les `texture` et `zombieTexture` d'un fichier 1.12.2, une apparence complète fournie par un pack, sont copiées vers ces deux chemins lorsque le pack n'a rien à cet endroit, et l'apparence est dessinée par-dessus celle du villageois.

### Échanges

*villageois et échanges*

`<namespace>/trades/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Clé            | Requis | Valeur            | Défaut | Rôle                                                                                                                            |
| -------------- | ------ | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------- |
| `profession`   | oui    | nom de profession |        | À qui appartient cet échange. Un nom vanilla 1.12.2 avec sa `career` est aussi lu, voir plus haut                               |
| `level`        | non    | entier            | `1`    | À quel palier d'échange il apparaît, de 1 à 5. Un niveau plus élevé rejoint le niveau 5, le plus haut qu'un villageois atteigne |
| `buy`          | oui    | pile              | aucun  | Ce que le villageois prend, écrit comme une pile (voir plus bas). Un échange sans objet acheté ou vendu est ignoré              |
| `buySecondary` | non    | pile              | aucun  | Un second objet que le villageois prend en plus de `buy`, écrit de la même façon                                                |
| `sell`         | oui    | pile              | aucun  | Ce que le villageois remet, écrit comme une pile (voir plus bas)                                                                |
| `maxUses`      | non    | entier            | `12`   | Nombre d'utilisations avant le verrouillage                                                                                     |
| `xp`           | non    | entier            | `2`    | Expérience que le villageois gagne par échange vers son niveau suivant                                                          |

Un fichier peut aussi retirer des échanges avant d'ajouter les siens.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Clé                  | Requis | Valeur                                                    | Défaut | Rôle                                                                                                                         |
| -------------------- | ------ | --------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | non    | liste                                                     | aucun  | Entrées qui retirent des échanges, en plus de `trades` ou à sa place                                                         |
| `clear[].profession` | oui    | nom de profession                                         |        | Profession dont retirer les échanges. Un nom vanilla 1.12.2 est aussi lu                                                     |
| `clear[].career`     | non    | nom de carrière                                           | tous   | Limite une profession 1.12.2 à une seule carrière                                                                            |
| `clear[].level`      | non    | entier                                                    | tous   | Le palier à vider, de `1` à `5`. Tout autre nombre journalise une erreur et ignore l'entrée                                  |
| `clear[].requires`   | non    | liste d'identifiants de mods ou d'espaces de noms de pack | aucun  | L'entrée est ignorée sauf si toutes sont présentes                                                                           |
| `clear[].sells`      | non    | sélecteurs d'objets                                       | aucun  | Retire seulement les échanges dont l'objet obtenu correspond ; les autres échanges du métier restent                         |
| `clear[].buys`       | non    | sélecteurs d'objets                                       | aucun  | Retire seulement les échanges dont un objet de prix correspond dans l'un ou l'autre emplacement de prix ; les autres restent |

`sells` et `buys` prennent un nom ou une liste de noms : `mod:item`, `mod:*` pour tout un mod, `#tag` et `@tab:Label`. Avec les deux, un échange doit correspondre aux deux pour être retiré. Un vidage avec `sells` ou `buys` retire les échanges correspondants des listes que la profession a déjà, dans le `level` donné, et laisse le reste. Un sélecteur qui ne correspond à aucun objet écrit une ligne dans le journal qui nomme le fichier et le sélecteur, et cette entrée ne retire rien.

Vider retire les échanges donnés par vanilla et les autres mods, après que chaque mod a ajouté les siens et avant ceux de votre pack. Une profession 1.12.2 sans carrière couvre toutes les professions que ses carrières sont devenues : `minecraft:farmer` vide donc le fermier, le pêcheur, le berger et le fabricant de flèches. Les villageois qui ont déjà des échanges les gardent. Vider le niveau 1 sans rien ajouter laisse un villageois qui ne peut pas échanger. Les échanges du pack passent désormais après ceux des autres mods au même niveau.

Une pile est `item` avec `min` (`1`) et `max` (`min`) : un prix fixe n'est donc que `min`. Un `nbt` facultatif contient les données de l'objet sous forme de texte, dans la même forme que sur 1.12.2.

Un échange peut aussi dépendre du joueur qui ouvre la fenêtre. Un joueur qui ne remplit pas une condition ne voit pas l'échange, et les autres joueurs ne sont pas touchés. Toutes les conditions doivent être remplies, et elles sont vérifiées à chaque ouverture de la fenêtre.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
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

| Clé                         | Requis | Valeur                                        | Défaut   | Rôle                                                                                                                                                                                                                                                            |
| --------------------------- | ------ | --------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | non    | `namespace:path`                              | aucun    | Seul un joueur qui a ce progrès voit l'échange                                                                                                                                                                                                                  |
| `notTeam`                   | non    | texte ou liste                                | aucun    | L'échange est masqué aux membres de ces équipes du tableau des scores                                                                                                                                                                                           |
| `anyTeam`                   | non    | booléen                                       | `false`  | `true` : seul un joueur faisant partie d'une équipe du tableau des scores voit l'échange                                                                                                                                                                        |
| `team`                      | non    | nom d'équipe                                  | aucun    | Seul un membre de cette équipe du tableau des scores voit l'échange                                                                                                                                                                                             |
| `scoreOf`                   | non    | `player` ou `team`                            | `player` | À qui appartient la ligne lue pour `objective` : au joueur, ou à l'équipe du joueur                                                                                                                                                                             |
| `objective`, `scoreAtLeast` | non    | texte, entier                                 | aucun    | Seul un joueur dont le score dans l'objectif atteint au moins cette valeur voit l'échange. Les deux sont nécessaires, et un joueur sans score échoue                                                                                                            |
| `priceScale`                | non    | objet                                         | aucun    | Multiplie la quantité de `buy` par `clamp(1 + score * perPoint, min, max)`, arrondie, d'au moins 1 et d'au plus la taille de la pile. `objective` et `perPoint` sont requis, `min` vaut `0.0` par défaut et `max` `10.0`, et un joueur sans score compte pour 0 |
| `dimensions`                | non    | liste d'identifiants ou de noms de dimensions | aucun    | Proposé uniquement lorsque le villageois se trouve dans l'une de ces dimensions, par nom, comme `the_nether`, ou par identifiant complet, comme `minecraft:the_nether`                                                                                          |
| `environments`              | non    | liste de noms d'environnements                | aucun    | Proposé uniquement quand l'un de ces environnements est actif à la position du villageois. C'est une condition sur l'échange ; la liste `trades` d'un environnement est une autre façon de donner d'autres échanges à un villageois                             |
| `seasons`                   | non    | liste de noms de saisons                      | aucun    | Proposé uniquement lorsque la dimension du villageois est dans l'une de ces saisons                                                                                                                                                                             |

`priceScale` ne change que `buy`, jamais `buySecondary`, et le coût ainsi mis à l'échelle reçoit encore par-dessus la demande et la réputation du jeu. Le jeu distingue un échange conditionnel des autres échanges du villageois par sa profession et ses objets (`buy`, `buySecondary` et `sell`) : donnez-lui donc des objets qu'aucun autre échange de cette profession n'utilise. Deux échanges du pack avec les mêmes objets : le second est ignoré et consigné dans le journal. Les villageois dont les échanges ont déjà été générés les conservent.

---

## Marchand itinérant

*artisanat, butin et commerce*

`<namespace>/wandering_traders/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Le marchand itinérant a deux réserves d'échanges, une générique et une rare. Un fichier ajoute des échanges à l'une ou à l'autre, et peut d'abord retirer des échanges, comme le fait un fichier d'échanges de villageois.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Clé                     | Requis | Valeur              | Défaut   | Rôle                                                                                              |
| ----------------------- | ------ | ------------------- | -------- | ------------------------------------------------------------------------------------------------- |
| `trades`                | non    | liste               | aucun    | Échanges ajoutés au marchand itinérant                                                            |
| `trades[].sell`         | oui    | pile                |          | Ce que le marchand donne : `item`, `min`, `max`, `nbt`, comme dans un échange de villageois       |
| `trades[].buy`          | oui    | pile                |          | Le premier objet de prix, écrit comme `sell`                                                      |
| `trades[].buySecondary` | non    | pile                | aucun    | Le second objet de prix, écrit comme `sell`                                                       |
| `trades[].maxUses`      | non    | entier              | `12`     | Nombre d'utilisations avant le verrouillage                                                       |
| `trades[].xp`           | non    | entier              | `2`      | Expérience que le joueur gagne par échange                                                        |
| `trades[].rare`         | non    | booléen             | `false`  | `true` : l'échange rejoint la réserve rare ; `false` : la réserve générique                       |
| `trades[].requires`     | non    | liste de mods       | aucun    | L'échange est ignoré sauf si tous sont chargés                                                    |
| `clear`                 | non    | liste               | aucun    | Entrées qui retirent des échanges, en plus de `trades` ou à sa place                              |
| `clear[].rare`          | non    | booléen             | les deux | `true` : seulement la réserve rare ; `false` : seulement la réserve générique ; absent : les deux |
| `clear[].requires`      | non    | liste de mods       | aucun    | L'entrée est ignorée sauf si tous sont présents                                                   |
| `clear[].sells`         | non    | sélecteurs d'objets | aucun    | Retire seulement les échanges dont l'objet obtenu correspond ; les autres restent                 |
| `clear[].buys`          | non    | sélecteurs d'objets | aucun    | Retire seulement les échanges dont un objet de prix correspond dans l'un ou l'autre emplacement   |

Vider retire les échanges donnés par vanilla et les autres mods, après que chaque mod a ajouté les siens et avant ceux de votre pack. `sells` et `buys` prennent un nom ou une liste de noms, comme dans un vidage de villageois, et un sélecteur qui ne correspond à aucun objet écrit une ligne dans le journal et cette entrée ne retire rien. Les conditions de villageois comme `advancement` ou `team` ne s'appliquent pas à un marchand itinérant. Le jeu ne peut pas tirer un échange rare d'une réserve vide : quand les retraits laisseraient la réserve rare vide sans qu'aucun échange rare ne soit ajouté, les échanges rares restent et une ligne d'erreur nomme les fichiers. La réserve générique peut rester vide.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-2.md) · [Suivant →](05-creatures-and-hazards.md)
