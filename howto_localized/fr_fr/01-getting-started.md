[Sommaire](../../HOWTO.md#français) · [← Précédent](00-resource-data-pack-loader.md) · [Suivant →](02-how-packs-work.md)

# Premiers pas

## Ce que c'est

*premiers pas*

Resource Data Pack Loader (RDPL) lit un seul dossier, `rdploader`, et accomplit trois tâches :

- **Surcharges.** Un fichier placé dans le dossier remplace celui que le jeu ou un mod aurait chargé. Pas d'interrupteur, pas de réglage par monde, rien à activer pour les joueurs.
- **Nouveau contenu.** Des définitions JSON enregistrent des blocs, des objets, des fluides, des biomes, des dimensions, des potions et des villageois. Pas de Java, pas de jar.
- **Contrôle.** Bloquer la génération des minerais, des biomes, des structures ou des recettes, aplatir la bedrock, régler les taux d'apparition, vider l'Overworld, définir les valeurs par défaut du monde.

## Où vont les fichiers

*premiers pas*

Un pack a deux racines, les mêmes que celles d'un pack vanilla. `assets/` contient ce que le client affiche et fait entendre : modèles, états de bloc, textures, fichiers de langue, sons et textes de l'introduction. `data/` contient tout le reste : toutes les définitions que ce mod lit, ainsi que les fichiers de données vanilla qu'un pack remplace. Chaque chemin de ce guide est écrit à partir du namespace, donc `<namespace>/blocks/*.json` correspond à `data/mypack/blocks/ruby_ore.json` sur le disque pour un pack dont le namespace est `mypack`, et `<namespace>/models/` correspond à `assets/mypack/models/`. Chaque section rappelle son propre chemin sous son titre.

Sous `data/` :

| Chemin                                       | Ce qu'il contient                                                                                                                                                                                                                                   |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                  | Définitions de blocs. [Blocs](03-blocks-and-items-1.md#blocs)                                                                                                                                                                                       |
| `<namespace>/curioslots/*.json`              | Types d'emplacement Curios dans lesquels un objet peut être porté. [Emplacements Curios](03-blocks-and-items-1.md#emplacements-curios)                                                                                                              |
| `<namespace>/items/*.json`                   | Définitions d'objets. [Objets](03-blocks-and-items-1.md#objets)                                                                                                                                                                                     |
| `<namespace>/fluids/*.json`                  | Fluides, avec un bloc et un seau. [Fluides](03-blocks-and-items-2.md#fluides)                                                                                                                                                                       |
| `<namespace>/fluid_rules/*.json`             | Réactions sur l'eau et la lave vanilla. [Règles sur l'eau et la lave](03-blocks-and-items-2.md#règles-sur-leau-et-la-lave)                                                                                                                          |
| `<namespace>/materials/*.json`               | Matériaux d'outils et d'armures. [Matériaux, onglets, sons, tags](03-blocks-and-items-2.md#matériaux-onglets-sons-tags)                                                                                                                             |
| `<namespace>/tabs/*.json`                    | Onglets créatifs. [Matériaux, onglets, sons, tags](03-blocks-and-items-2.md#matériaux-onglets-sons-tags)                                                                                                                                            |
| `<namespace>/sounds/*.json`                  | Événements sonores. [Matériaux, onglets, sons, tags](03-blocks-and-items-2.md#matériaux-onglets-sons-tags)                                                                                                                                          |
| `<namespace>/biomes/*.json`                  | Définitions de biomes. [Biomes](06-the-world.md#biomes)                                                                                                                                                                                             |
| `<namespace>/worldgen/*.json`                | Ce qui se génère, et où. [Entrées de worldgen](07-generating-the-world.md#entrées-de-worldgen)                                                                                                                                                      |
| `<namespace>/caveregions/*.json`             | Régions nommées peintes sur le sous-sol. [Régions de grottes](06-the-world.md#régions-de-grottes)                                                                                                                                                   |
| `<namespace>/dimensions/*.json`              | Définitions de dimensions. [Dimensions](06-the-world.md#dimensions)                                                                                                                                                                                 |
| `<namespace>/worldtemplates/*.json`          | Tous les réglages d'un monde dans un seul fichier. [Modèles de monde](06-the-world.md#modèles-de-monde)                                                                                                                                             |
| `<namespace>/worldintro/*.json`              | Pages affichées quand un joueur entre dans le monde. [Introduction au monde](08-game-modes.md#introduction-au-monde)                                                                                                                                |
| `<namespace>/gates/*.json`                   | Conditions des portails et des dimensions. [Portails et passages](06-the-world.md#portails-et-passages)                                                                                                                                             |
| `<namespace>/gamerules/*.json`               | Règles de jeu des nouveaux mondes. [Règles de jeu](06-the-world.md#règles-de-jeu)                                                                                                                                                                   |
| `<namespace>/teams/*.json`                   | Camps du tableau des scores vanilla, et ce qui les rejoint. [Équipes](08-game-modes.md#équipes)                                                                                                                                                     |
| `<namespace>/scoring/*.json`                 | Objectifs, points et fin d'une partie. [Score](08-game-modes.md#score)                                                                                                                                                                              |
| `<namespace>/raids/*.json`                   | Vagues qui s'abattent sur un village quand un joueur y apporte un présage. [Raids](08-game-modes.md#raids)                                                                                                                                          |
| `<namespace>/entities/*.json`                | Variantes d'entités construites sur des entités existantes. [Variantes d'entités](05-creatures-and-hazards.md#variantes-dentités)                                                                                                                   |
| `<namespace>/hardness/*.json`                | Temps de minage et multiplicateurs d'explosion pour des groupes de blocs. [Groupes de dureté](03-blocks-and-items-2.md#groupes-de-dureté)                                                                                                           |
| `<namespace>/affixes/*.json`                 | Bonus d'attribut aléatoires et châsses qu'un objet tire la première fois qu'un joueur le tient. [Affixes et châsses](04-crafting-loot-and-trade.md#affixes-et-châsses)                                                                              |
| `<namespace>/gems/*.json`                    | Objets qu'une enclume enchâsse pour un bonus d'attribut. [Affixes et châsses](04-crafting-loot-and-trade.md#affixes-et-châsses)                                                                                                                     |
| `<namespace>/anvils/*.json`                  | Enchantements qu'une enclume applique à un objet nommé, un progrès qu'elle octroie, et un verrou jusque-là. [Travail à l'enclume](04-crafting-loot-and-trade.md#travail-à-lenclume)                                                                 |
| `<namespace>/enchanting/*.json`              | Ce que la table d'enchantement propose, demande et prend : par enchantement, par objet et en tout. [Table d'enchantement](04-crafting-loot-and-trade.md#table-denchantement)                                                                        |
| `<namespace>/sleeping/*.json`                | Si un lit fixe le point d'apparition, combien de joueurs doivent dormir pour passer la nuit, et les lignes annoncées quand les joueurs dorment, se réveillent et que le matin arrive. [Sommeil](04-crafting-loot-and-trade.md#sommeil)              |
| `<namespace>/cards/*.json`                   | Cartes affichées à l'écran sur un déclencheur, et les messages que ce mod dit lui-même. [Cartes](08-game-modes.md#cartes)                                                                                                                           |
| `<namespace>/dialogs/*.json`                 | Conversation ramifiée avec une variante d'entité : nœuds de texte et réponses qui continuent, exécutent une fonction ou montrent une carte. [Dialogues](08-game-modes.md#dialogues)                                                                 |
| `<namespace>/dice/*.json`                    | Dés du pack aux faces pondérées, paquets de cartes, qui entend un lancer, et la formulation des résultats. [Dés et paquets](08-game-modes.md#dés-et-paquets)                                                                                        |
| `<namespace>/games/*.json`                   | Jeux de plateau avec des créatures comme pièces : le plateau, les pièces et leur façon de se déplacer, et ce que rapporte un résultat. [Jeux de plateau](08-game-modes.md#jeux-de-plateau)                                                          |
| `<namespace>/ranks/*.json`                   | Paliers aléatoires qu'un mob peut tirer en apparaissant : santé en plus, dégâts, effets, butin et une étiquette de nom. [Rangs de mobs](05-creatures-and-hazards.md#rangs-de-mobs)                                                                  |
| `<namespace>/hearts/*.json`                  | Cœurs en plus qu'un joueur gagne grâce à des progrès, un régime varié ou le score d'une équipe, conservés avec le joueur, et les façons de les reperdre. [Récompenses de santé maximale](05-creatures-and-hazards.md#récompenses-de-santé-maximale) |
| `<namespace>/orders/*.json`                  | Travaux que des variantes d'entité font pour un joueur à un coffre. [Ordres de travail](05-creatures-and-hazards.md#ordres-de-travail)                                                                                                              |
| `<namespace>/exposures/*.json`               | Dangers qui exposent les joueurs près de blocs nommés, portant des objets nommés ou dans des dimensions, biomes, structures, régions de grottes ou hauteurs nommés. [Expositions](05-creatures-and-hazards.md#expositions)                          |
| `<namespace>/overrides/<target>/<name>.json` | Propriétés de blocs, d'objets et de types de potions existants, modifiées sur place. [Surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés)                                                                                  |
| `<namespace>/villages/*.json`                | Parcelles qu'une ville ou un village peut construire. [Parcelles de village](07-generating-the-world.md#parcelles-de-village)                                                                                                                       |
| `<namespace>/pathintersects/*.json`          | Motifs peints là où les routes de village se croisent. [Routes de village](09-control-1.md#routes-de-village)                                                                                                                                       |
| `<namespace>/structuremaps/*.json`           | Modèles assemblés en un grand bâtiment sur une grille. [Cartes de structures](07-generating-the-world.md#cartes-de-structures)                                                                                                                      |
| `<namespace>/citymaps/*.json`                | Un plan de rues dessiné à partir duquel une ville est aménagée au lieu d'être tirée au hasard. [Cartes de plan des villes](07-generating-the-world.md#cartes-de-plan-des-villes)                                                                    |
| `<namespace>/portalframes/*.json`            | Cadres qu'un joueur peut construire et allumer. [Cadres de portail](06-the-world.md#cadres-de-portail)                                                                                                                                              |
| `<namespace>/blastplaster/*.json`            | Ce que fait Blast Plaster après une explosion, par dimension. [Intégration de Blast Plaster](10-other-mods.md#intégration-de-blast-plaster)                                                                                                         |
| `<namespace>/structures/*.nbt`               | Modèles, pour les pousses, `imprint` et les surcharges de mods. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                 |
| `<namespace>/recipes/*.json`                 | Recettes d'artisanat, ajoutées ou remplacées. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                                   |
| `<namespace>/recipe_removals/*.json`         | Recettes supprimées par nom, namespace ou résultat. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                             |
| `<namespace>/recipe_swaps/*.json`            | Objet remplacé par un autre dans les recettes d'artisanat et de cuisson. [Échanges de recettes](04-crafting-loot-and-trade.md#échanges-de-recettes)                                                                                                 |
| `<namespace>/zones/*.json`                   | Zones fixes où les joueurs ne peuvent pas casser, poser, utiliser, ouvrir ni voler. [Règles de zone](08-game-modes.md#règles-de-zone)                                                                                                               |
| `<namespace>/schedules/*.json`               | Une fonction exécutée sur un minuteur, une fois ou en boucle, en tant que le serveur. [Planifications](05-creatures-and-hazards.md#planifications)                                                                                                  |
| `<namespace>/commands/*.json`                | Vos propres commandes slash à arguments typés, qui lancent une fonction ou un script. [Commandes de pack](11-reference.md#commandes-de-pack)                                                                                                        |
| `<namespace>/syncdata/*.json`                | Valeurs nommées conservées pour chaque joueur et pour le monde, définies et affichées par les cartes, dialogues, commandes et scripts. [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées)                                   |
| `<namespace>/command_guards/*.json`          | Bloque une autre commande pour les joueurs tant qu'une condition n'est pas remplie. [Gardes de commande](11-reference.md#gardes-de-commande)                                                                                                        |
| `<namespace>/scripts/events/*.json`          | Un script exécuté quand un événement de jeu se produit, comme la pose d'un bloc ou la connexion d'un joueur. [Scripts](09-control-1.md#scripts)                                                                                                     |
| `<namespace>/scripts/registries/*.json`      | Un script exécuté pendant que le jeu enregistre ses objets, pour en ajouter à un registre. [Scripts de registre](09-control-1.md#scripts-de-registre)                                                                                               |
| `<namespace>/item_locks/*.json`              | Objets masqués dans les listes d'un joueur tant qu'il n'a pas obtenu un progrès. [Verrous d'objets](04-crafting-loot-and-trade.md#verrous-dobjets)                                                                                                  |
| `<namespace>/weights/*.json`                 | Poids des objets, une limite de charge et des paliers d'encombrement. [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                            |
| `<namespace>/recipe_locks/*.json`            | Recettes qui restent fermées tant qu'un joueur n'a pas obtenu un progrès. [Verrous de recettes](04-crafting-loot-and-trade.md#verrous-de-recettes)                                                                                                  |
| `<namespace>/craft_rules/*.json`             | Ce que fabriquent les recettes d'artisanat nommées, ce qu'elles laissent dans la grille et qui peut les fabriquer. [Règles d'artisanat](04-crafting-loot-and-trade.md#règles-dartisanat)                                                            |
| `<namespace>/for_each/*.json`                | Générateurs qui écrivent des fichiers de pack à partir d'un modèle, une fois par correspondance. [Générateurs](04-crafting-loot-and-trade.md#générateurs)                                                                                           |
| `<namespace>/spawn_locks/*.json`             | Créatures qui n'apparaissent pas tant que les conditions ne sont pas remplies. [Verrous d'apparition](05-creatures-and-hazards.md#verrous-dapparition)                                                                                              |
| `<namespace>/spawn_swaps/*.json`             | Mobs qui apparaissent sous une autre forme, et copies en plus à côté. [Remplacements au spawn](05-creatures-and-hazards.md#remplacements-au-spawn)                                                                                                  |
| `<namespace>/hurt_rules/*.json`              | Des mobs qui en blessent d'autres sont annulés ou exécutent une fonction. [Règles de dégâts](05-creatures-and-hazards.md#règles-de-dégâts)                                                                                                          |
| `<namespace>/disabled/*.json`                | Blocs et objets retirés du jeu. [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés)                                                                                                                              |
| `<namespace>/furnace/*.json`                 | Recettes de fourneau ajoutées et retirées. [Recettes de fourneau et combustibles](04-crafting-loot-and-trade.md#recettes-de-fourneau-et-combustibles)                                                                                               |
| `<namespace>/tooltips/*.json`                | Lignes d'infobulle supplémentaires. [Infobulles](04-crafting-loot-and-trade.md#infobulles)                                                                                                                                                          |
| `<namespace>/fuels/*.json`                   | Durées de combustion. [Recettes de fourneau et combustibles](04-crafting-loot-and-trade.md#recettes-de-fourneau-et-combustibles)                                                                                                                    |
| `<namespace>/brewing/*.json`                 | Recettes de l'alambic. [Potions, types de potions et alchimie](04-crafting-loot-and-trade.md#potions-types-de-potions-et-alchimie)                                                                                                                  |
| `<namespace>/potions/*.json`                 | Effets de potions. [Potions, types de potions et alchimie](04-crafting-loot-and-trade.md#potions-types-de-potions-et-alchimie)                                                                                                                      |
| `<namespace>/potion_types/*.json`            | Potions en bouteille construites à partir de ces effets. [Potions, types de potions et alchimie](04-crafting-loot-and-trade.md#potions-types-de-potions-et-alchimie)                                                                                |
| `<namespace>/enchantments/*.json`            | Enchantements personnalisés. [Enchantements](04-crafting-loot-and-trade.md#enchantements)                                                                                                                                                           |
| `<namespace>/villagers/*.json`               | Métiers de villageois. [Villageois et échanges](04-crafting-loot-and-trade.md#villageois-et-échanges)                                                                                                                                               |
| `<namespace>/trades/*.json`                  | Ce que les métiers achètent et vendent. [Villageois et échanges](04-crafting-loot-and-trade.md#villageois-et-échanges)                                                                                                                              |
| `<namespace>/loot_tables/*.json`             | Tables de butin, remplacées. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                                                    |
| `<namespace>/loot_injections/*.json`         | Un groupe ajouté à une table qui existe déjà. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                                   |
| `<namespace>/loot_removals/*.json`           | Entrées retirées d'une table qui existe déjà, ou table entière vidée. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                           |
| `<namespace>/block_drops/*.json`             | Butins supplémentaires ou de remplacement pour des blocs que le pack ne possède pas. [Butins des blocs](04-crafting-loot-and-trade.md#butins-des-blocs)                                                                                             |
| `<namespace>/harvests/*.json`                | Cultures récoltées et replantées par clic droit. [Récolte par clic droit](04-crafting-loot-and-trade.md#récolte-par-clic-droit)                                                                                                                     |
| `<namespace>/veins/*.json`                   | Groupes de blocs qu'un outil mine d'un seul coup, avec une limite et un coût en faim. [Minage de filons](04-crafting-loot-and-trade.md#minage-de-filons)                                                                                            |
| `<namespace>/carries/*.json`                 | Blocs et mobs qu'un joueur accroupi ramasse et repose. [Portage](04-crafting-loot-and-trade.md#portage)                                                                                                                                             |
| `<namespace>/breeding/*.json`                | Aliments qui font se reproduire et attirent les animaux. [Aliments de reproduction](05-creatures-and-hazards.md#aliments-de-reproduction)                                                                                                           |
| `<namespace>/mob_drops/*.json`               | Objets retirés de ce que laissent les mobs nommés, ou ajoutés à ces drops. [Butin des mobs](04-crafting-loot-and-trade.md#butin-des-mobs)                                                                                                           |
| `<namespace>/player_loot/*.json`             | Une table de butin tirée à la mort d'un joueur. [Butin des joueurs](04-crafting-loot-and-trade.md#butin-des-joueurs)                                                                                                                                |
| `<namespace>/soulbound/*.json`               | Objets qui restent avec le joueur après la mort. [Objets liés à l'âme](04-crafting-loot-and-trade.md#objets-liés-à-lâme)                                                                                                                            |
| `<namespace>/diets/*.json`                   | Des règles qui font qu'un aliment répété nourrit moins et qu'un régime varié nourrit plus. [Variété alimentaire](04-crafting-loot-and-trade.md#variété-alimentaire)                                                                                 |
| `<namespace>/columns/*.json`                 | Suites de blocs qui tombent et cassent avec le bloc que le joueur casse, au-dessus de lui. [Colonnes qui tombent](04-crafting-loot-and-trade.md#colonnes-qui-tombent)                                                                               |
| `<namespace>/leaf_decay/*.json`              | Feuilles voisines d'un bloc qui change, qui se dégradent après un court délai. [Dégradation des feuilles](04-crafting-loot-and-trade.md#dégradation-des-feuilles)                                                                                   |
| `<namespace>/tree_growth/*.json`             | Les pousses de vanilla et des autres mods font pousser leurs arbres quelques blocs à la fois. [Règles de croissance des arbres](04-crafting-loot-and-trade.md#règles-de-croissance-des-arbres)                                                      |
| `<namespace>/flower_spreads/*.json`          | Fleurs supplémentaires placées autour de l'herbe ou d'un autre bloc quand on y utilise de la poudre d'os. [Propagation des fleurs](04-crafting-loot-and-trade.md#propagation-des-fleurs)                                                            |
| `<namespace>/paired_doors/*.json`            | Une porte voisine de son partenaire en miroir s'ouvre et se ferme avec elle. [Portes appariées](04-crafting-loot-and-trade.md#portes-appariées)                                                                                                     |
| `<namespace>/piston_conversions/*.json`      | Blocs qui se transforment en un autre bloc quand un piston les pousse. [Conversions par piston](04-crafting-loot-and-trade.md#conversions-par-piston)                                                                                               |
| `<namespace>/item_in_fluid/*.json`           | Objets lâchés qui se transforment en un autre objet après avoir séjourné dans un fluide. [Conversions d'objets dans le monde](04-crafting-loot-and-trade.md#conversions-dobjets-dans-le-monde)                                                      |
| `<namespace>/burn_conversions/*.json`        | Objets lâchés qui se transforment en un autre objet quand ils prennent feu. [Conversions d'objets dans le monde](04-crafting-loot-and-trade.md#conversions-dobjets-dans-le-monde)                                                                   |
| `<namespace>/dispenser_behaviors/*.json`     | Ce que fait un distributeur avec un objet. [Comportements de distributeur](04-crafting-loot-and-trade.md#comportements-de-distributeur)                                                                                                             |
| `<namespace>/explosion_conversions/*.json`   | Blocs et objets lâchés qu'une explosion transforme en autre chose. [Conversions par explosion](04-crafting-loot-and-trade.md#conversions-par-explosion)                                                                                             |
| `<namespace>/wandering_traders/*.json`       | Échanges ajoutés au marchand itinérant ou retirés de celui-ci. [Marchand itinérant](04-crafting-loot-and-trade.md#marchand-itinérant)                                                                                                               |
| `<namespace>/compostables/*.json`            | Objets qu'un composteur accepte, et la probabilité que chacun fasse monter son niveau. [Compostables](03-blocks-and-items-2.md#compostables)                                                                                                        |
| `<namespace>/grass_seeds/*.json`             | Les graines que peut lâcher la casse de l'herbe. [Graines d'herbe](03-blocks-and-items-2.md#graines-dherbe)                                                                                                                                         |
| `<namespace>/advancements/*.json`            | Progrès. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                                                                        |
| `<namespace>/functions/*.mcfunction`         | Fichiers de fonctions. [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)                                                                                                                                          |
| `<namespace>/tags/<kind>/*.json`             | Tags, au format propre au jeu. [Matériaux, onglets, sons, tags](03-blocks-and-items-2.md#matériaux-onglets-sons-tags)                                                                                                                               |
| `<namespace>/registry_remap/*.json`          | Anciens noms associés aux nouveaux. [Renommages du registre](02-how-packs-work.md#renommages-du-registre)                                                                                                                                           |

Sous `assets/` :

| Chemin                                                                                          | Ce qu'il contient                                                                                                                          |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | Les dossiers d'assets habituels. [Modèles, états de bloc et textures](03-blocks-and-items-1.md#modèles-états-de-bloc-et-textures)          |
| `<namespace>/langgates/<name>/`                                                                 | Entrées de langue chargées seulement tant qu'une condition est remplie. [Portes de langue](04-crafting-loot-and-trade.md#portes-de-langue) |
| `<namespace>/sounds.json`                                                                       | L'index des sons que lit le jeu, à côté des définitions de `sounds/` sous `data/`                                                          |
| `<namespace>/texts/*.txt`                                                                       | Fichiers de texte brut, utilisés par l'introduction au monde. [Introduction au monde](08-game-modes.md#introduction-au-monde)              |

**1.21.1** nomme les dossiers de données vanilla au singulier : `loot_table/`, `recipe/`, `advancement/`, `function/`, `structure/`, `tags/item/`, `tags/block/`. Un pack peut utiliser l'une ou l'autre graphie ici ; les noms au pluriel ci-dessus sont lus comme leurs jumeaux au singulier, de sorte qu'un seul pack sert les deux versions.

## Lire les tableaux

*premiers pas*

Chaque fichier est du JSON standard. Voici une entrée de worldgen représentative :

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": ["minecraft:overworld", "minecraft:the_nether"]
}
```

Les tableaux de clés de ce document indiquent si une clé est requise, ce qu'elle contient et sa valeur par défaut en cas d'omission. Les valeurs non reconnues sont consignées dans le journal et remplacées par la valeur par défaut ; elles ne font pas planter le jeu. Types de valeurs utilisés partout :

| Quand un tableau dit                                       | Vous écrivez                                                                                                                                                                                              |
| ---------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| entier                                                     | `8`                                                                                                                                                                                                       |
| entier, ticks                                              | `100` (20 ticks = 1 seconde)                                                                                                                                                                              |
| entier ou intervalle                                       | `8`, ou `{ "min": 4, "max": 12 }` pour un tirage entre les deux                                                                                                                                           |
| 0 à 15, 1 à 100 et similaires                              | un entier compris dans ces bornes                                                                                                                                                                         |
| flottant                                                   | `0.5`                                                                                                                                                                                                     |
| booléen                                                    | `true` ou `false`                                                                                                                                                                                         |
| texte                                                      | `"mots entre guillemets"`                                                                                                                                                                                 |
| nom de bloc, nom d'objet                                   | `"minecraft:stone"`. Un état de bloc est le nom accompagné de `properties` : `{ "block": "minecraft:oak_log", "properties": { "axis": "x" } }`                                                            |
| `namespace:name`                                           | `"mypack:ruby_ore"`                                                                                                                                                                                       |
| nom de biome, nom de son, nom d'onglet                     | la même forme `namespace:name` entre guillemets                                                                                                                                                           |
| id de dimension                                            | `"minecraft:overworld"`, `"minecraft:the_nether"`, `"minecraft:the_end"` ou le `"mypack:verdant"` propre à un pack. Les nombres 1.12.2 `0`, `-1` et `1` sont toujours acceptés comme ces trois dimensions |
| couleur hexadécimale                                       | six chiffres hexadécimaux, `"A0C8FF"`, `#` facultatif                                                                                                                                                     |
| chemin de texture                                          | `"mypack:block/ruby_ore"`                                                                                                                                                                                 |
| liste d'entiers                                            | `[4, 12]`                                                                                                                                                                                                 |
| liste de noms de blocs                                     | `["minecraft:stone", "minecraft:andesite"]`                                                                                                                                                               |
| liste de noms de biomes                                    | `["minecraft:windswept_hills", "mypack:ruby_hills"]`                                                                                                                                                      |
| liste de types de biomes                                   | `["mountain", "forest"]`, les mots de type listés sous [Listes de valeurs](11-reference.md#listes-de-valeurs), chacun représentant un tag de biome                                                        |
| liste d'ids de mods ou de namespaces de packs              | `["quark", "mypack"]`                                                                                                                                                                                     |
| liste d'objets                                             | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, clés selon le tableau propre à cet objet                                                                                                          |
| objet                                                      | `{ "type": "cluster" }`, clés selon son propre tableau                                                                                                                                                    |
| objet associant rôle et biome, nom de variante et variante | les clés viennent en premier, les valeurs en second : `{ "ocean": "mypack:ruby_ocean" }`                                                                                                                  |

La plupart des définitions acceptent aussi `requires`, une liste d'ids de mods ou de namespaces de packs qui doivent être présents, faute de quoi le fichier est ignoré.

## La règle unique

*premiers pas*

Ouvrez le jar, trouvez le fichier à modifier et copiez son chemin à partir de `assets` ou `data` :

```
assets/minecraft/textures/block/iron_ore.png                 (in the Minecraft jar)
rdploader/assets/minecraft/textures/block/iron_ore.png       (your override)

data/minecraft/loot_tables/blocks/iron_ore.json              (in the Minecraft jar)
rdploader/data/minecraft/loot_tables/blocks/iron_ore.json    (your override)
```

Le chemin situé après `assets` ou `data` est toujours identique à celui qui se trouve dans le jar. Rien n'est renommé ni déplacé.

## Organiser les packs

*premiers pas*

Les fichiers en vrac fonctionnent sous `rdploader/assets/<namespace>/` et `rdploader/data/<namespace>/`. Le regroupement fonctionne aussi, sous forme de zip. Un dossier dans `rdploader` n'est jamais un pack : il est ignoré avec un avertissement dans le journal, donc compressez un pack en zip avant de l'y placer. Lors de la compression, sélectionnez le contenu et compressez-le, pas le dossier qui le contient : un zip dont le niveau supérieur est un dossier enveloppant `assets` ou `data` est ignoré, et le journal le signale.

```
rdploader/assets/minecraft/textures/block/iron_ore.png
rdploader/MyTextures.zip
```

**Packs dans le mauvais dossier.** Au démarrage, avant de lire `rdploader`, RDPL parcourt le dossier `resourcepacks` du jeu et le dossier `datapacks` de chaque monde (sur un serveur dédié, le monde que désigne `level-name`) et déplace dans `rdploader` tout zip de pack RDPL qu'il trouve. Un zip est un pack RDPL quand il contient des fichiers de définition RDPL, comme `data/<namespace>/blocks/` ou, pour un pack 1.12.2, `assets/<namespace>/blocks/`. Un simple pack de ressources ou de données reste où il est. Un zip dont `rdploader` contient déjà le nom est laissé en place, de même qu'un pack RDPL qui est un dossier ; les deux donnent un avertissement. Chaque déplacement est écrit dans `logs/rdpl.log`. Le jeu retire de lui-même un pack déplacé de la liste des packs de ressources ou des packs de données du monde, et RDPL le charge depuis `rdploader` dès lors.

**Priorité.** Quand deux packs contiennent le même fichier, préfixez les noms avec `RDPL` et un nombre ; les nombres plus élevés se chargent plus tard et l'emportent :

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Insensible à la casse ; une espace, un tiret ou un tiret bas après le nombre est facultatif ; le préfixe est masqué dans le nom affiché. Un pack sans préfixe se charge en premier et perd face à tout pack numéroté. La priorité ordonne aussi les entrées de worldgen, ce qui compte quand un pack pose des blocs qu'un autre remplace.

**Au sein d'un même pack.** Les namespaces se chargent dans l'ordre alphabétique ; dans chaque namespace, les fichiers du dossier de version passent d'abord, puis ceux du reste du pack, puis ceux que RDPL convertit à partir d'un pack conçu pour une autre version du jeu, triés par chemin. Deux fichiers ne partagent jamais le même chemin, donc la plupart du contenu ne peut pas entrer en conflit au sein d'un pack. Ce qui est nommé dans le fichier le peut : les équipes et les objectifs de score gardent la première définition et consignent une erreur, tandis que les dés, les decks, les règles de jeu, les règles de récolte, les réglages de Blast Plaster et les renommages du registre gardent la dernière. Un jeu n'est nommé que par son chemin ; le même chemin dans deux namespaces garde donc le premier.

**Désactiver un pack** en ajoutant `.disabled` à son nom.

**Un seul zip pour toutes les versions.** Un zip peut contenir un dossier `versions/<version>/` pour chaque version de Minecraft qu'il prend en charge : `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/`, et pour 26.x la version exacte qui s'exécute, `versions/26.1.2/`, `versions/26.2/`, `versions/26.3/` ou `versions/26.4.1/`. Chacun est organisé comme la racine d'un pack pour cette version, `pack.mcmeta` compris. Un fichier situé sous le dossier de la version en cours est lu à la place du fichier racine qu'il remplace, au chemin que lit cette version : sur 1.20.1, `assets/mypack/blocks/ruby_ore.json` d'une racine 1.12.2 est remplacé par `versions/1.20.1/data/mypack/blocks/ruby_ore.json`, et son `assets/mypack/textures/blocks/ruby_ore.png` par `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png` ; sur 1.21.1 et 26.x, les dossiers de données vanilla prennent leur forme au singulier, donc un fichier `recipes/` à la racine est remplacé par un fichier sous `recipe/`. La racine est partagée par toutes les versions, et le dossier d'une autre version n'est jamais lu. Une fois le dossier de la version en cours présent, que le portage l'ait écrit ou que l'auteur du pack l'ait fait, la racine n'est plus convertie : les fichiers racine que cette version lit tels quels, comme les sons, restent chargés, et tout fichier racine prévu pour une autre version qu'il faudrait déplacer ou réécrire est ignoré, si bien que son remplaçant va dans le dossier de version. Placez à la racine ce que toutes les versions lisent de la même façon et seulement ce qui diffère dans un dossier de version, et un seul zip se charge sur les quatre.

**Les packs se convertissent d'une version à l'autre.** Charger un pack écrit pour une autre ligne le convertit la première fois, de la même manière, en écrivant ce qui a changé dans son propre dossier `versions/<version>/` comme ci-dessus ; cela se produit automatiquement au chargement, y compris celui que déclenche un `/rdpl reload` ou un `/rdplserver reload`, jamais par une commande à part. Chaque paire de versions se convertit dans les deux sens, donc un pack 1.12.2, 1.20.1, 1.21.1 ou 26.x se charge sur toutes les autres. Un pack 26.3 se charge aussi sur chaque ligne, lu selon le format 26.2 sur les plus anciennes, et un pack plus ancien se charge sur 26.3. Un pack 26.4.1 se charge aussi sur chaque ligne, lu selon le format 26.3 sur les plus anciennes, et un pack plus ancien se charge sur 26.4.1. Ce qu'un côté possède et que l'autre ne peut pas contenir est abandonné, et le journal nomme chaque abandon : en descendant depuis 26.3, entre autres, les fonctions de densité de débogage, l'exclusion d'aquifère et le niveau de surface propres à un pack, et les commandes que la 26.2 n'a pas ; en montant vers 26.3, le `depth` et le `offset` d'une cible d'apparition et les clés de filons de minerai du routeur de bruit ; en descendant depuis 26.4.1, entre autres, le test `saddle` d'un prédicat d'entité, une largeur de tronc et le composant de comportement de distribution ; en montant vers 26.4.1, la température et la taille de densité d'un fluide. [Clés non reprises](11-reference.md#clés-non-reprises) les énumère toutes.

Un `pack.mcmeta` à la racine du zip est bienvenu mais pas nécessaire : le mod présente chaque pack au jeu sous une entrée qui lui est propre, avec le format de pack attendu par le jeu, de sorte qu'un pack ne devient jamais obsolète à cause d'un numéro de format. Placez un `pack.png` à côté pour donner une icône à l'entrée du dossier. Sans lui, l'entrée affiche l'icône de RDPL.

### Dossiers entre parenthèses

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Un dossier dont le nom est entre parenthèses trie les fichiers sans changer leurs ids. Il est retiré du chemin de l'id ou de recherche, sur tout chemin situé sous `assets/` ou `data/`, et même au-dessus de l'espace de noms.

| Cas                                          | Ce qui se passe                                                                                                                                                                                                                                     |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `(ores)`                                     | Retiré du chemin                                                                                                                                                                                                                                    |
| `(ores`, `a(b)`, `()`, `(a)(b)`              | Un dossier normal qui reste dans le chemin, avec un seul avertissement dans le journal ; les ids qui n'admettent pas les parenthèses font perdre le fichier                                                                                         |
| Un fichier nommé `(ruby).json`               | Seuls les dossiers comptent, donc le nom reste                                                                                                                                                                                                      |
| Deux fichiers qui tombent sur un même chemin | Une erreur est journalisée et le premier est conservé. Les fichiers sont triés selon leur chemin écrit, et `(` passe avant les chiffres, les lettres, `_`, `-` et `.`, donc `blocks/(ores)/x.json` l'emporte sur `blocks/x.json` et `(a)` sur `(b)` |
| Un pack sans `pack_format`                   | Son format est lu dans les noms de dossiers ; gardez donc hors des parenthèses les dossiers qui indiquent son format                                                                                                                                |

## Packs de ressources : qui l'emporte

*premiers pas*

Par défaut, les fichiers RDPL se placent au-dessus des packs de ressources qu'un joueur sélectionne, donc un pack de ressources ne peut pas les surcharger. Ajoutez `O` ou `N` après le préfixe `RDPL` pour décider pack par pack :

```
rdploader/RDPLO Branding        always wins; resource packs cannot touch it
rdploader/RDPLN BaseTextures    a resource pack can override it
rdploader/RDPL1O Seasonal       priority and override combined
```

Les packs sans lettre suivent l'option de configuration `overrideResourcePacks`. `/rdpl list` signale les packs qui surchargent. La lettre doit terminer le préfixe (suivie d'une espace, d'un tiret, d'un tiret bas ou de rien), donc `RDPLOverhaul` est un pack nommé `Overhaul`, pas un indicateur `O`.

Les mêmes niveaux s'appliquent aux packs de données. Un pack marqué `N` se place sous les packs de données qu'un monde porte dans son propre dossier `datapacks`, et un pack marqué `O` se place au-dessus.

### La liste des packs

Un fichier placé dans `assets/<namespace>/packlist/` décide comment la liste des packs de ressources du jeu traite chaque pack de ressources côté client, y compris ceux de RDPL. Sans fichier, la liste se comporte comme avant.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

Un pack est désigné par son identifiant : le nom du fichier dans `resourcepacks`, avec ou sans `file/`, puis `RDPL` et `RDPL (overriding)` pour les packs de RDPL, et `vanilla` pour celui du jeu. Les packs se fusionnent dans l'ordre des packs : un pack ultérieur l'emporte pour chaque clé et chaque identifiant, et un `defaultPacks` ultérieur remplace entièrement le précédent. Les modifications prennent effet au prochain démarrage du jeu.

| Clé du fichier   | Type   | Défaut | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | liste  | vide   | Packs activés la première fois que le jeu démarre sans aucune sélection. RDPL note dans `rdploader/config/packlist.seen` qu'il a déjà vérifié.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `reloadFailures` | nombre | 0      | Après ce nombre de rechargements de ressources échoués dans une session, la sélection devient `defaultPacks` au lieu de rien. 0 conserve le comportement du jeu. En 26.1.2, un pack dont le shader principal ne compile pas fait planter le client au démarrage, avant que tout repli puisse s'exécuter ; c'est un bug de vanilla corrigé en 26.2. Sélectionner un tel pack dans l'écran rétablit le jeu sur toutes les versions. Si les packs conservés après un rechargement échoué échouent aussi, les règles qui les gardent actifs s'arrêtent pour cette session, et le jeu se termine sur l'écran titre sans pack cassé ; les rechargements échoués se répètent à chaque redémarrage tant que le pack reste requis. |
| `packs`          | objet  | vide   | Réglages par identifiant de pack, ci-dessous.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

| Clé du pack     | Type                   | Défaut  | Ce qu'elle fait                                                                                                                                                                                                                                        |
| --------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `title`         | texte ou clé de langue | -       | Remplace le nom affiché dans la liste.                                                                                                                                                                                                                 |
| `description`   | texte ou clé de langue | -       | Remplace la description affichée dans la liste.                                                                                                                                                                                                        |
| `compatible`    | true ou false          | `false` | `true` : Pas d'avertissement d'incompatibilité, et le jeu ne retire jamais le pack de la sélection à cause de son format. `false` : L'avertissement d'incompatibilité s'affiche, et le jeu peut retirer le pack de la sélection à cause de son format. |
| `hidden`        | true ou false          | `false` | `true` : Le pack reste activé et n'est pas listé. Il devient aussi obligatoire. `false` : Le pack est listé et peut être activé ou désactivé.                                                                                                          |
| `required`      | true ou false          | `false` | `true` : Le pack est toujours activé et ne peut pas être désactivé. `false` : Le pack peut être activé ou désactivé.                                                                                                                                   |
| `position`      | `top` ou `bottom`      | -       | Où le pack se place à son activation. Avec `fixedPosition`, où il reste.                                                                                                                                                                               |
| `fixedPosition` | true ou false          | `false` | `true` : Le pack ne peut être ni déplacé ni dépassé. Il devient aussi obligatoire, puisque le jeu ne sauvegarde aucun pack fixe. `false` : Le pack peut être déplacé et dépassé comme les autres.                                                      |

Les packs de RDPL et ceux du jeu restent toujours activés ; `required: false` n'en désactive aucun. Sur 1.12.2, `vanilla` n'accepte que `title`, `description` et `hidden`, puisque le pack du jeu n'est pas un choix listé à cet endroit. Seuls les niveaux `N` et `O` décident de la place des packs de RDPL ; `position` sur `RDPL` ou `RDPL (overriding)` ne fait donc rien et est consigné comme une erreur.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](00-resource-data-pack-loader.md) · [Suivant →](02-how-packs-work.md)
