[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-2.md) · [Suivant →](11-reference.md)

# Autres mods

## Universal Tweaks

*autres mods*

Universal Tweaks recoupe plusieurs des ajustements vanilla de ce mod. Là où ils se recoupent, ce mod s'efface (consigné à chaque fois, en nommant ce qui a été ignoré) plutôt que de laisser deux mods modifier la même méthode.

| Ce qui se recoupe           | Quand ce mod s'efface                         |
| --------------------------- | --------------------------------------------- |
| `promptLeafDecay`           | Universal Tweaks a `Fast Leaf Decay` à `true` |
| `lenientPaths`              | Universal Tweaks a `Lenient Paths` à `true`   |
| `cactusMaxHeight`           | Universal Tweaks est installé                 |
| `caneMaxHeight`             | Universal Tweaks est installé                 |
| Retour du portail du Nether | Universal Tweaks est installé                 |

Les deux premiers lisent les propres interrupteurs d'Universal Tweaks dans `config/Universal Tweaks - Tweaks.cfg`, si bien qu'en désactiver un là-bas rend cette tâche à ce mod. La paire de hauteurs n'a pas d'interrupteur de ce genre à lire, seulement `Cactus Size` et `Sugar Cane Size`, si bien que ce mod s'efface dès qu'Universal Tweaks est présent et que vous réglez la hauteur là-bas.

**Retour du portail du Nether** : ce mod enregistre l'endroit où vous êtes entré dans le Nether et vous y ramène, au lieu de la recherche du portail le plus proche de vanilla. Universal Tweaks a sa propre gestion, donc cela est entièrement ignoré lorsqu'il est installé.

**Rien de tout cela ne touche un pack.** Tout ce qui précède concerne les cactus, la canne à sucre, les feuilles, les chemins et les portails de Minecraft lui-même. Les blocs que définit votre pack portent leur propre comportement, et les portails de pack sous `portals/*.json` forment un système distinct qu'Universal Tweaks ne voit jamais.

## Mo' Villages

*autres mods*

Mo' Villages ajoute des biomes de village et remplace des matériaux de village, deux choses que les packs peuvent aussi régler. Contrairement aux recoupements avec Universal Tweaks, ici le pack garde le dernier mot.

| Ce qui se recoupe                    | Ce qui se passe                                                                                                                                                                                              |
| ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing` pour les villages | Mo' Villages fixe son propre espacement à partir de `villageDistance` après que ce mod a demandé le sien. Si un pack a nommé un espacement, ce mod rétablit sa valeur et le signale une fois dans le journal |
| `villageBlocks`                      | Mo' Villages remplace les matériaux de village par biome et marque le remplacement comme définitif. La table d'un pack est appliquée après, donc le pack l'emporte                                           |
| `structureBiomes` pour les villages  | Mo' Villages ajoute ses biomes à la liste propre du jeu. Une liste blanche de pack décide toujours de ce qui survit                                                                                          |

Rien ici ne demande d'activation. Si un pack ne précise ni espacement ni table de blocs, Mo' Villages est laissé libre de faire comme il l'entend.

Deux choses à savoir quand les deux sont installés. Mo' Villages règle aussi `minTownSeparation`, ce qui ne fait absolument rien en 1.12 : le champ est écrit une fois et jamais lu, ni par le jeu ni par ce mod. Et les blocs d'un village sont décidés par biome par Mo' Villages avant l'exécution de `villageBlocks`, si bien qu'en associant à la fois le bloc d'origine et le bloc par lequel Mo' Villages l'a remplacé, on couvre un village dans les deux cas, `minecraft:cobblestone=...` et `minecraft:brick_block=...` ensemble.

## CoFH World

*autres mods*

Les mods qui exigent CoFH World se chargent sans lui, l'exigence étant retirée automatiquement, sauf pour les mods qui appellent réellement son API et planteraient.

Leur propre génération n'a alors pas lieu, parce que CoFH World est ce qui lit leurs `assets/<modid>/world/*.json`. Un pack est censé y suppléer.

À défaut, `readCofhWorldFiles` lit ces fichiers directement dans les jars des mods et les génère par l'intermédiaire de ce mod. Sa valeur par défaut est `false`, et il s'efface quand le vrai CoFH World est installé, qui génère alors normalement. Chaque générateur et chaque distribution de CoFH qui produit quelque chose est converti, associé aux formes et aux propagations ci-dessus. Les formes sont la géométrie propre à ce mod, si bien qu'un lac ou une flèche n'aura pas exactement le même aspect. Les listes de structures pondérées, les tables de rotation et de miroir, les listes de blocs ignorés et l'effilement des stalagmites sont tous repris. L'effilement est reproduit par la forme plutôt que par la formule, si bien que le contour d'une flèche est proche mais pas identique.

Transposer les fichiers dans un pack est la voie prise en charge, et le seul moyen de modifier ce qu'ils génèrent.

## Lost Cities

*autres mods*

Lost Cities remplace le générateur de l'overworld par le sien, si bien que tout ce qui est branché sur le générateur ordinaire cesserait de fonctionner dans ses mondes. Une compatibilité qui ne se charge que lorsque Lost Cities est installé reprend trois choses :

- `generatorOptions` façonne le terrain entre les villes et sous elles. Lost Cities ne lit que les réglages de bruit, si bien que le niveau du sol, le niveau de l'eau, les grottes, les lacs et les interrupteurs de structures proviennent de ses propres profils, et `seaLevel` ne fait rien dans ses mondes ; le résumé du journal le dit. `terrainWorldTypes` le conditionne comme n'importe quel autre type, reconnu sous le nom `lostcities`.
- Un monde du vide fonctionne, y compris celui que produit une liste de biomes entièrement bloquée. Les villes et le terrain disparaissent tous deux, et la plateforme et le point d'apparition se comportent comme partout ailleurs.
- Le `stoneBlock` d'un biome de pack remplace la pierre dessous, sur tous les types de paysage qu'a Lost Cities, normal, flottant, spatial et caverne.

Ce mod n'a pas à modifier les villes elles-mêmes. Leur taille et leur fréquence, les matériaux des bâtiments, le niveau du sol et de l'eau, tout cela se trouve dans les propres fichiers de profil de Lost Cities sous `config/lostcities`, et son JSON de bâtiments passe par son propre réglage `assets` au même endroit. Un pack qui fournit un monde Lost Cities fournit ces fichiers avec lui, de la même façon qu'il fournit la configuration de n'importe quel autre mod.

`worldType` réglé sur `lostcities` fait de chaque nouveau monde un monde Lost Cities, de la même façon qu'il en fait un monde `biomesop` ou `realistic`. Forcer un type abandonne les réglages que le monde aurait portés, si bien que le monde se retrouve sur le profil par défaut de Lost Cities, et `defaultProfile` dans `config/lostcities/general.cfg` nomme lequel c'est. Dans l'autre sens, un pack qui force un type différent retire Lost Cities à un joueur qui l'avait choisi, si bien qu'un pack qui veut laisser ce choix ouvert ajoute `lostcities` à `worldTypeExceptions`.

Tout le reste n'est jamais passé par le générateur et fonctionne comme partout ailleurs : le worldgen de pack, le blocage des minerais et des biomes, l'espacement des structures et les générateurs de monstres, la bedrock plate, le retrogen, la prégénération, et ses deux tables de butin de coffre se surchargent et reçoivent des ajouts comme les autres.

## Intégration de Blast Plaster

*autres mods*

`<namespace>/blastplaster/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'empilent.

Blast Plaster (une dépendance de ce mod) gère le comportement après explosion : réparation des cratères bloc par bloc, abattage des arbres en tenant compte de leur forme, contrôle des butins. Seul, il lit une configuration globale unique. Piloté par un pack, il répond **dimension par dimension**, et le pack fournit la décision au lieu de demander aux joueurs de modifier une configuration. L'abattage des arbres de village réutilise aussi sa géométrie d'arbre, ce qui explique pourquoi un arbre au-dessus d'une nouvelle route tombe en entier. Sans fichiers de pack, Blast Plaster se comporte exactement comme s'il était installé seul.

Les clés écrites tout en haut du fichier s'appliquent partout ; un bloc `dimensions` les surcharge pour une dimension par son identifiant. Tout ce qu'un pack ne nomme jamais garde ce que dit la configuration propre à Blast Plaster, si bien qu'un pack règle les quelques-unes qui l'intéressent et laisse le reste tranquille.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` est l'interrupteur principal : `HEAL` restaure le cratère avec le temps, `EJECT_DROPS` laisse le trou et fait tomber environ un tiers des blocs (comportement vanilla), `VISUAL_TOSS` laisse le trou et ne fait rien tomber. Piloté par un pack, la valeur par défaut est `EJECT_DROPS` (et non le `HEAL` de Blast Plaster), si bien qu'une installation non configurée se comporte comme vanilla.

| Clé                                                                                                         | Valeur                               | Rôle                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Ce qui se passe après la détonation                                                                                                                                                                                                                                                                                                                                  |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | vrai ou faux                         | `true` : ces explosions sont prises en charge. `false` : elles sont laissées de côté                                                                                                                                                                                                                                                                                 |
| `processPlayerIgnitedTNT`                                                                                   | vrai ou faux                         | `true` : le TNT allumé par un joueur est pris en charge avec le reste. `false` : il est laissé de côté                                                                                                                                                                                                                                                               |
| `customEntitiesToHeal`                                                                                      | liste de noms d'entités              | Les explosions d'autres mods, nommées `modid:entité`                                                                                                                                                                                                                                                                                                                 |
| `healFullTrees`                                                                                             | vrai ou faux                         | `true` : un arbre entamé par une explosion est pris ou restauré en entier. `false` : il est cisaillé                                                                                                                                                                                                                                                                 |
| `maxTreeSize`                                                                                               | nombre                               | Le plus grand nombre de blocs qu'un arbre peut revendiquer avant d'être laissé tranquille                                                                                                                                                                                                                                                                            |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | nombre                               | Combien de temps avant que la réparation commence, et à quel point son rythme est irrégulier                                                                                                                                                                                                                                                                         |
| `overrideBlocks`                                                                                            | vrai ou faux                         | `true` : la réparation écrase ce qui a été construit depuis dans le trou. `false` : la réparation laisse en place ce qui a été construit là                                                                                                                                                                                                                          |
| `enableFakeTossedBlocks`                                                                                    | vrai ou faux                         | `true` : les débris qui jaillissent de l'explosion. `false` : aucun débris ne jaillit de l'explosion                                                                                                                                                                                                                                                                 |
| `enableExplosionFlash`                                                                                      | vrai ou faux                         | `true` : l'éclair lumineux au moment de l'explosion. `false` : aucun éclair                                                                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | nombre                               | Combien de temps dure l'éclair, son intensité, combien de particules il projette et combien de fois il pulse                                                                                                                                                                                                                                                         |
| `enableExplosionSmoke`                                                                                      | vrai ou faux                         | `true` : la colonne de fumée qui suit. `false` : aucune fumée                                                                                                                                                                                                                                                                                                        |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | nombre                               | Combien de temps la fumée persiste et son épaisseur                                                                                                                                                                                                                                                                                                                  |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | vrai ou faux                         | `playerTNTAlwaysDrops` `true` : le TNT d'un joueur fait toujours tomber de vrais objets et retire les blocs, quel que soit le mode d'explosion ; `false` : il suit le mode. `playerTNTDropFullBlocks` `true` : ces drops sont les blocs entiers, comme avec le toucher de soie ; `false` : les drops normaux des blocs                                               |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | vrai ou faux                         | `enableDropSuppression` `true` : dans les modes de réparation et de projection, aucun objet parasite (graines, bâtons, lianes) n'apparaît lors d'une explosion ; `false` : ils peuvent apparaître. `dtSpecialDrops` `true` : les blocs de Dynamic Trees ne font tomber que la bûche simple de l'arbre et des bâtons ; `false` : les objets complets de Dynamic Trees |
| `preventMobDrops`                                                                                           | vrai ou faux                         | `true` : les mobs tués par une explosion ne font pas tomber leur butin. `false` : ils font quand même tomber leur butin                                                                                                                                                                                                                                              |
| `blockConversions`                                                                                          | liste de règles                      | En quoi se transforme un bloc soufflé au lieu de revenir tel quel, si bien qu'une construction s'use d'un cran par explosion                                                                                                                                                                                                                                         |

`blockConversions` décide en quoi se transforme un bloc soufflé au lieu de revenir tel qu'il était. Une règle se lit `<source>=<résultat>[@chance]` : la source est un identifiant de bloc, un identifiant de bloc avec une méta (`minecraft:log:1`), ou un nom du dictionnaire des minerais précédé d'un `#` ; le résultat est un identifiant de bloc, un identifiant de bloc avec une méta, ou `nothing` pour laisser l'espace vide ; la chance va de 0.0 à 1.0 et vaut 1.0 par défaut. La première règle qui correspond l'emporte, si bien que les règles spécifiques vont au-dessus des règles générales, et un bloc qui est déjà le résultat d'une règle n'est jamais converti à nouveau — un mur perd un cran par explosion plutôt que de s'user jusqu'à disparaître.

**Apparence entièrement vanilla :** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` et `playerTNTAlwaysDrops` tous à `false`. Chaque clé peut être définie par dimension.

**Les clients vanilla** ne voient rien d'inhabituel. L'éclair est la seule fonctionnalité qui place un bloc, si bien qu'avec `vanillaClients` réglé sur `true` il est forcé à `false` ; tout le reste n'est que particules et objets qu'un client ordinaire comprend.

Ne sont pas des clés de pack : la journalisation de débogage de Blast Plaster et son association bûche-feuilles (l'identification des arbres doit avoir une seule réponse pour tout le jeu). Les deux restent dans la configuration propre à Blast Plaster.

## Matériaux de Tinkers' Construct

*autres mods*

`<namespace>/tinker_materials/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'empilent. Un fichier ajoute des matériaux à Tinkers' Construct, ou à son build Antique, et il est lu au démarrage avant que Tinkers ne finisse de se charger, si bien que les coulées de pièces et les recettes de fonderie que Tinkers construit à partir du fluide d'un matériau l'incluent. Les fichiers dont le `requires` n'est pas satisfait sont ignorés.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Clés de premier niveau :

| Clé               | Rôle                                                                                                                                                                      |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Identifiants de mods qui doivent être chargés, comme dans tout fichier de contenu                                                                                         |
| `removeMaterials` | Identifiants de matériaux à retirer de Tinkers. S'exécute en premier dans le fichier, si bien qu'un fichier peut retirer un matériau et en ajouter un de même identifiant |
| `materials`       | Nouveaux matériaux, ci-dessous. Un identifiant déjà existant est ignoré avec une erreur ; utilisez `edits` pour lui                                                       |
| `edits`           | Modifications de matériaux déjà existants, ci-dessous. S'exécute après `materials`                                                                                        |

Clés d'une entrée `materials` :

| Clé            | Rôle                                                                                                                                                                                                 |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | En minuscules, sans espaces. Obligatoire                                                                                                                                                             |
| `color`        | Couleur en `#RRGGBB`. Blanc par défaut                                                                                                                                                               |
| `displayName`  | Nom affiché dans le jeu. Sans lui, Tinkers cherche `material.<id>.name` dans un fichier de langue                                                                                                    |
| `craftable`    | `true` permet de fabriquer le matériau dans l'établi de pièces à partir de ses objets. `false` par défaut                                                                                            |
| `fluid`        | Nom de fluide enregistré ; le matériau devient coulable. Un fluide inconnu ignore le matériau                                                                                                        |
| `ore`          | Nom du dictionnaire des minerais du lingot ; c'est aussi l'objet représentatif                                                                                                                       |
| `repair`       | Liste d'objets de réparation. Chacun a un `ore` ou un `item` (avec `meta` facultatif), `needed` (objets consommés, 1 par défaut) et `matched` (lingots de valeur de réparation donnés, 1 par défaut) |
| `shard`        | `{"item": "mod:name", "meta": 0}`, l'objet rendu comme éclat (valant la moitié d'un lingot)                                                                                                          |
| `traits`       | Identifiants de traits existants, ajoutés par défaut                                                                                                                                                 |
| Blocs de stats | Listés plus bas                                                                                                                                                                                      |

Les blocs de stats servent dans `materials` et dans `edits`. Dans une modification, un champ omis garde la valeur actuelle du matériau ; dans un nouveau matériau, il prend la valeur par défaut.

| Clé                      | Champs (défaut)                                                                                                                                                                                                                                    |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                                     |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                                 |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                                   |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                                   |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                                   |
| `projectile`             | `{}` ; marque le matériau comme utilisable pour les têtes de projectiles. Une stat de tête l'ajoute d'elle-même                                                                                                                                    |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                                  |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                                 |
| `core`, `plates`, `trim` | Stats de Construct's Armory : `core` a `durability` (1.0) et `defense` (0.0) ; `plates` a `modifier` (1.0), `durability` (0.0), `toughness` (0.0) ; `trim` a `durability` (0.0). Ignorés avec une erreur quand Construct's Armory n'est pas chargé |

Clés d'une entrée `edits` :

| Clé            | Rôle                                                                                                      |
| -------------- | --------------------------------------------------------------------------------------------------------- |
| `id`           | Un matériau existant. Un identifiant inconnu ignore l'entrée. Obligatoire                                 |
| Blocs de stats | Remplacent ce bloc ; les champs omis restent tels quels. Une stat que le matériau n'avait pas est ajoutée |
| `traits`       | Identifiants de traits existants à ajouter par défaut                                                     |
| `removeTraits` | Identifiants de traits à retirer du matériau, de toutes ses listes de stats                               |

Les modifications s'exécutent à l'initialisation de RDPL. Construct's Armory ajoute ses traits d'armure aux matériaux vanilla dans sa propre initialisation, si bien que retirer l'un de ces traits peut ne pas tenir ; les stats d'armure ne sont pas touchées.

RDPL n'ajoute aucune recette de fonte pour le lingot : Tinkers construit lui-même la coulée de la pièce à partir du fluide. Avec `vanillaClients` réglé sur `true`, rien de ce qui est ici n'est enregistré, comme pour tout autre contenu qui ajoute au jeu.

Lignes du journal :

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` et `Loaded N Tinkers material removal(s)`, une fois tous les fichiers lus.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Laissé de côté :

| Élément                              | Raison                                                                                                                                                           |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Définir un nouveau trait             | Un trait de Tinkers est du code Java (une sous-classe de `ModifierTrait`), il ne peut donc pas être une donnée. Un matériau utilise les traits qui existent déjà |
| Matériaux cachés                     | Tinkers retire les matériaux cachés à la fin de la post-init, sauf si une intégration de Tinkers les montre, et une intégration est du code                      |
| Fonction de localisation             | Une fonction de script ; `displayName` couvre un nom fixe                                                                                                        |
| Retirer un trait de tout le registre | Seul le retrait d'un trait d'un matériau est une donnée                                                                                                          |

## Types d'infusion de Mekanism

*autres mods*

`<namespace>/infusion_types/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers s'empilent. Un fichier ajoute des types d'infusion à Mekanism, les sortes d'infusion que prend l'infuseur métallurgique, et peut faire d'un objet une source de l'un d'eux. Les types sont enregistrés au démarrage, avant l'assemblage des textures de blocs, si bien que l'icône est reprise du pack sans autre étape. Les ponts de recettes du mod atteignent ensuite le nouveau type par son nom, comme `mekanism:metallurgic_infuser` le fait avec `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Clé        | Requis | Valeur          | Défaut | Rôle                                                                                                                                                                                                                     |
| ---------- | ------ | --------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | non    | liste de textes | aucun  | Identifiants de mods, espaces de noms de packs ou options `config:` qui doivent être présents                                                                                                                            |
| `remove`   | non    | liste de textes | aucun  | Noms de types d'infusion existants à retirer, écrits exactement comme Mekanism les nomme. S'exécute avant `types`, si bien qu'un fichier peut retirer un type et en ajouter un de même nom                               |
| `name`     | oui    | texte           | aucun  | Le nom du type. Un nom que Mekanism possède déjà est consigné et ignoré                                                                                                                                                  |
| `texture`  | oui    | ressource       | aucun  | L'icône, sous forme de chemin sous `textures/`. `mypack:blocks/infuse/sapphire` est `assets/mypack/textures/blocks/infuse/sapphire.png`, une image de 16 par 16. Seul le client en a besoin                              |
| `items`    | non    | liste d'objets  | aucun  | Objets qui comptent comme cette infusion. Chacun a un `item`, écrit comme dans les autres dossiers de packs, et un `amount` de 1 ou plus. Un mauvais objet ou une mauvaise quantité est consigné et cet objet est ignoré |

Le nom du type dans le jeu est la clé de langue `infuse.<name>`, que fournit le fichier de langue du pack. Un serveur a aussi besoin du fichier, car une machine ou un objet sauvegardé nomme son type, et Mekanism cherche ce nom au chargement. Une erreur dans un type est consignée et n'arrête pas les autres. Un nom de `remove` que Mekanism ne possède pas est consigné comme `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`, et un retrait qui échoue comme `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Mods de tombes

*autres mods*

Aucune configuration nécessaire. Les objets de `player_loot` rejoignent les butins de mort ordinaires avant qu'un mod de tombes ne les lise, si bien qu'ils finissent dans la tombe avec l'inventaire — cela fonctionne avec Gravestone, GraveStone Mod, Corail Tombstone et tout autre mod qui lit la liste des butins de mort. Par entrée, `dropLoose` contourne cette liste pour que les objets restent au sol pour le tueur au lieu d'aller dans la tombe. Les clés et la mise en garde sur `dropLoose` : [Butin des joueurs](04-crafting-loot-and-trade.md#butin-des-joueurs).

## Fichiers de visualisation JEI

*autres mods*

`<namespace>/viewer/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Un fichier de visualisation règle ce que JEI affiche sans rien changer au jeu : il ajoute des pages de description, masque des objets, des fluides, des recettes et des catégories entières, ajoute des piles d'objets, distingue les variantes d'un objet et désigne des catalyseurs. Il ne fait rien sans JEI ; Had Enough Items accepte les extensions JEI, donc il lit aussi ces fichiers.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Clé                | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, espaces de noms ou options `config:` qui doivent être présents, comme dans tout fichier de pack                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `info`             | Chaque entrée porte une liste `items` et un `text`. Le texte est une clé de langue, traduite depuis `assets/<namespace>/lang` du pack quand la page est dessinée. Un objet écrit `#name` désigne tous les objets de ce nom du dictionnaire des minerais                                                                                                                                                                                                                                                                      |
| `hide_recipes`     | Les clés d'un sélecteur de recette (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) masquent des recettes d'artisanat par id ; JEI ne connaît l'id que des recettes d'artisanat, si bien que les autres recettes se masquent par leur catégorie. `types` liste ici des ids de catégorie JEI comme `minecraft.fuel` et masque chacune avec ses recettes. Un id qu'aucune extension chargée n'enregistre est journalisé et la catégorie reste affichée comme avant                                     |
| `add_items`        | Piles d'objets ajoutées à la liste des objets, écrites comme un id d'objet avec un `{nbt}` facultatif, comme `minecraft:diamond_sword{tier:2}`. JEI affiche une entrée par objet, donc une pile qui ne diffère de l'objet de base que par son NBT n'apparaît que si `subtypes` nomme ces clés NBT pour cet objet. Un objet inconnu est journalisé et ignoré                                                                                                                                                                  |
| `hide_items`       | Objets masqués de la liste des objets. Les noms s'écrivent comme dans les `names` d'un fichier désactivé, et `#name` prend un nom du dictionnaire des minerais. Les objets restent dans le jeu                                                                                                                                                                                                                                                                                                                               |
| `hide_fluids`      | Fluides masqués de JEI, par nom de fluide comme `lava`. Un nom qui n'est pas un fluide enregistré est journalisé et ignoré                                                                                                                                                                                                                                                                                                                                                                                                   |
| `subtypes`         | Un objet qui associe un id d'objet à une liste de clés NBT de premier niveau. Les piles de cet objet dont les valeurs listées diffèrent ont leurs propres entrées et leurs propres recherches de recettes dans JEI                                                                                                                                                                                                                                                                                                           |
| `catalysts`        | Chaque entrée nomme une catégorie JEI par son id dans `category`, et les `items` à montrer comme catalyseurs : la page de recette de cette catégorie les affiche, et une recherche sur eux trouve la catégorie                                                                                                                                                                                                                                                                                                               |
| `remove_catalysts` | Chaque entrée nomme une catégorie JEI par son id dans `category`, et les `items` retirés de ses catalyseurs, quel que soit le mod qui les a ajoutés ; la catégorie reste. Les noms s'écrivent comme dans `hide_items`. Un id qu'aucune extension n'enregistre ne correspond à rien                                                                                                                                                                                                                                           |
| `hide_info`        | Objets écrits comme dans `hide_items`. Chaque page de description de la catégorie `jei.information` de JEI qui en liste un est masquée, quel que soit le mod qui l'a ajoutée                                                                                                                                                                                                                                                                                                                                                 |
| `category_order`   | Ids de catégories JEI. Les catégories listées passent en premier, dans cet ordre, et les autres suivent dans leur ordre habituel. Les fichiers s'empilent dans l'ordre de chargement                                                                                                                                                                                                                                                                                                                                         |
| `add_fluids`       | Fluides ajoutés à la liste des ingrédients de JEI, par nom de fluide, à raison de 1000 mB chacun. Un nom qui n'est pas un fluide enregistré est journalisé et ignoré                                                                                                                                                                                                                                                                                                                                                         |
| `add_ingredients`  | Pour les types d'ingrédients autres que les objets et les fluides. Chaque entrée a un `type`, le champ statique de l'`IIngredientType` d'un mod écrit `package.Class.FIELD` (par exemple `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), et `entries`, les identifiants uniques JEI des ingrédients, avec un `*` final pour un préfixe. Il ramène des ingrédients enregistrés qui avaient été masqués ; il ne peut pas en créer que JEI n'a jamais enregistrés. Un type ou une entrée introuvable est journalisé et ignoré |
| `hide_ingredients` | Mêmes entrées que `add_ingredients` ; les ingrédients correspondants sont masqués de JEI. Les ingrédients restent dans le jeu. Il masque aussi les fluides, avec le type `mezz.jei.api.ingredients.VanillaTypes.FLUID` et l'identifiant JEI de chaque fluide, `fluid:` suivi de son nom, par exemple `fluid:lava`.                                                                                                                                                                                                           |
| `groups`           | JEI n'a pas d'API pour les groupes d'objets ; un fichier qui en liste est journalisé une fois par rechargement et les groupes ne sont pas affichés                                                                                                                                                                                                                                                                                                                                                                           |

Les fichiers sont relus par `/rdpl reload`, car JEI se redémarre à chaque rechargement des ressources ; F3+T fait de même.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-2.md) · [Suivant →](11-reference.md)
