[Sommaire](../../HOWTO.md#français) · [Suivant →](01-getting-started.md)

# Resource Data Pack Loader

**Un seul dossier qui remplace tout ce que Minecraft ou un mod fournit, définit du nouveau contenu à partir de JSON et contrôle ce qui se génère, dans tous les mondes, côté client comme côté serveur, sans rien à activer pour les joueurs.**

Quatorze exemples fonctionnels. Déposez-en un directement dans `rdploader` et observez la manière dont chaque fichier est écrit.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) utilise presque tous les types de fichiers que le loader lit : blocs, objets, un fluide, un onglet créatif, des biomes, un modèle de monde, une dimension derrière un portail, du worldgen, une potion et son alchimie, un villageois et ses échanges, des recettes, du butin, des surcharges d'éléments vanilla, un son, un progrès et une fonction. Son readme indique quoi vérifier en jeu.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) transforme l'Overworld en un vide où la worldgen flotte dans les airs, une forme par bande d'altitude, pour que chacune soit facile à observer isolément.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) place trois filons de minerai dans un Overworld ordinaire, un par motif de filon (simple, rubané et tubulaire), chacun avec des paliers riche, normal et pauvre, et quelques blocs repères en surface au-dessus pour les prospecter.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) suspend les trois mêmes motifs de filon dans un vide, pour que chaque forme se voie en entier.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) abaisse le fond de l'Overworld à -320, pour que 256 blocs de monde généré s'étendent sous celui de vanilla : le mélange de pierre des profondeurs, de l'andésite qui émerge peu à peu de l'ardoise des abîmes, les propres grottes de bruit du jeu jusqu'au fond, et trois régions de grottes à descendre, chacune avec sa décoration et son ambiance.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) ajoute des blocs et des objets portés qui contiennent un inventaire, de toutes les tailles, de trois emplacements jusqu'au maximum autorisé, avec une table de butin, le modèle du coffre teinté à partir de la feuille de vanilla, chaque texture dessinée comme une carte de pixels, et une bourse et une sacoche qui peuvent se porter dans Curios.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) crée un monde superplat couvert bord à bord de quartiers urbains, étendu à mille parcelles et ancré à l'origine, avec des rues en béton, des égouts en dessous, deux lignes de métro sous ceux-ci et une voie ferrée à travers la ville, et des bâtiments à ossature jusqu'à 123 blocs de haut.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) est cette même ville avec le monde relevé à 512 et les nuages à 384, des arbres le long des rues et des tours à ossature jusqu'à 251 blocs de haut sur des parcelles de 16, 32 et 64 de large. La ville n'a pas de limite : chaque quartier du monde est une ville à part entière, et les rues continuent où que l'on aille.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) dessine cette même ville à partir d'une carte de ville au lieu de la tirer au sort : une grille de caractères à 48 blocs par cellule, avec une palette qui nomme rues, places, ruelles et choix pondérés de bâtiments, de sorte que le plan des blocs est tracé à la main.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) oppose quatre factions dans une arène de bedrock sous une nuit permanente : chaque camp est une véritable équipe du tableau des scores de vanilla que ses mobs rejoignent en apparaissant, un camp marque des points pour chaque mob d'un autre camp qu'il tue, une manche se termine sur une carte au bout de deux minutes, et trois manches font une partie.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) place un monde plat autour d'un des villages du jeu et donne au joueur un Mauvais présage dès sa connexion : cinq vagues d'illageois de vanilla, une sorcière et les propres Pillards, Capitaines de raid, Lanceurs de hache et Ravageurs du pack, le présage et Héros du village sous forme d'effets propres au pack avec des icônes en cartes de pixels, le bloc de cloche propre au pack, une boisson qui ramène le présage, et les fonctions qui mettent fin au raid.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) fait d'un monde plat une salle de jeux : des dés pondérés propres au pack, un jeu de cartes de mobs qui se rebat tout seul et un jeu de la fortune qui reste vide jusqu'à ce qu'on le batte, un Gobelet à dés qui lance 2d6 d'un clic droit, un Duel de dés au tour par tour contre la Maison qui départage une égalité par tirage au sort, et des échecs et des dames joués avec des mobs contre l'ordinateur.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) construit tout seul une cour de travail à la fermeture de l'introduction et met des villageois au travail sur chaque type d'ordre de travail : un mineur dont la portée grandit avec sa pioche, un bûcheron qui garde ce qu'il abat, un fermier qui maintient une réserve fixe de blé et un porteur qui transporte de la pierre, chaque ordre ouvert par un panneau, un outil, une embauche ou un coffre de stock.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) montre chaque forme de script sur un petit sanctuaire : des entrées d'événement avec des scripts en ligne et en fichier pour les six événements, chaque filtre, `every`, les événements qu'un script annule, deux objets qui lancent un script à l'utilisation, et la plupart de ce que `rdpl` atteint, des données sauvegardées et des étapes jusqu'aux scores, aux cartes et à une structure.

Ce guide s'adresse aux versions 1.20.1 et 1.21.1. Elles lisent les mêmes packs ; les quelques endroits où les deux diffèrent sont signalés par **1.20.1** et **1.21.1**.

---

## Sommaire

**Premiers pas**
- [Ce que c'est](01-getting-started.md#ce-que-cest)
- [Où vont les fichiers](01-getting-started.md#où-vont-les-fichiers)
- [Lire les tableaux](01-getting-started.md#lire-les-tableaux)
- [La règle unique](01-getting-started.md#la-règle-unique)
- [Organiser les packs](01-getting-started.md#organiser-les-packs)
  - [Dossiers entre parenthèses](01-getting-started.md#dossiers-entre-parenthèses)
- [Packs de ressources : qui l'emporte](01-getting-started.md#packs-de-ressources--qui-lemporte)
  - [La liste des packs](01-getting-started.md#la-liste-des-packs)

**Fonctionnement des packs**
- [Fonctionnement des définitions](02-how-packs-work.md#fonctionnement-des-définitions)
- [Ce que vous pouvez surcharger](02-how-packs-work.md#ce-que-vous-pouvez-surcharger)
- [Packs côté serveur](02-how-packs-work.md#packs-côté-serveur)
- [Renommages du registre](02-how-packs-work.md#renommages-du-registre)
- [API du mod](02-how-packs-work.md#api-du-mod)
- [Packs écrits pour 1.12.2](02-how-packs-work.md#packs-écrits-pour-1122)

**Blocs et objets**
- [Blocs](03-blocks-and-items-1.md#blocs)
- [Plantes hautes](03-blocks-and-items-1.md#plantes-hautes)
- [Conteneurs](03-blocks-and-items-1.md#conteneurs)
- [Emplacements Curios](03-blocks-and-items-1.md#emplacements-curios)
- [Cloches](03-blocks-and-items-1.md#cloches)
- [Relais](03-blocks-and-items-1.md#relais)
- [Modèles, états de bloc et textures](03-blocks-and-items-1.md#modèles-états-de-bloc-et-textures)
- [Faire en sorte que vanilla traite correctement votre bloc](03-blocks-and-items-1.md#faire-en-sorte-que-vanilla-traite-correctement-votre-bloc)
- [Objets](03-blocks-and-items-1.md#objets)
  - [Objets dérivés](03-blocks-and-items-1.md#objets-dérivés)
- [Feux d'artifice](03-blocks-and-items-1.md#feux-dartifice)
- [Fluides](03-blocks-and-items-2.md#fluides)
- [Matériaux, onglets, sons, tags](03-blocks-and-items-2.md#matériaux-onglets-sons-tags)
- [Surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés)
- [Groupes de dureté](03-blocks-and-items-2.md#groupes-de-dureté)
- [Compostables](03-blocks-and-items-2.md#compostables)
- [Graines d'herbe](03-blocks-and-items-2.md#graines-dherbe)

**Artisanat, butin et commerce**
- [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés)
- [Verrous d'objets](04-crafting-loot-and-trade.md#verrous-dobjets)
- [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)
- [Recettes de fourneau et combustibles](04-crafting-loot-and-trade.md#recettes-de-fourneau-et-combustibles)
- [Suppressions de recettes](04-crafting-loot-and-trade.md#suppressions-de-recettes)
- [Échanges de recettes](04-crafting-loot-and-trade.md#échanges-de-recettes)
- [Verrous de recettes](04-crafting-loot-and-trade.md#verrous-de-recettes)
- [Règles d'artisanat](04-crafting-loot-and-trade.md#règles-dartisanat)
- [Générateurs](04-crafting-loot-and-trade.md#générateurs)
- [Infobulles](04-crafting-loot-and-trade.md#infobulles)
- [Entrées de langue conditionnelles](04-crafting-loot-and-trade.md#entrées-de-langue-conditionnelles)
- [Potions, types de potions et alchimie](04-crafting-loot-and-trade.md#potions-types-de-potions-et-alchimie)
- [Enchantements](04-crafting-loot-and-trade.md#enchantements)
- [Travail à l'enclume](04-crafting-loot-and-trade.md#travail-à-lenclume)
- [Affixes et châsses](04-crafting-loot-and-trade.md#affixes-et-châsses)
- [Table d'enchantement](04-crafting-loot-and-trade.md#table-denchantement)
- [Sommeil](04-crafting-loot-and-trade.md#sommeil)
- [Butins des blocs](04-crafting-loot-and-trade.md#butins-des-blocs)
- [Récolte par clic droit](04-crafting-loot-and-trade.md#récolte-par-clic-droit)
- [Minage de filons](04-crafting-loot-and-trade.md#minage-de-filons)
- [Colonnes qui tombent](04-crafting-loot-and-trade.md#colonnes-qui-tombent)
- [Dégradation des feuilles](04-crafting-loot-and-trade.md#dégradation-des-feuilles)
- [Règles de croissance des arbres](04-crafting-loot-and-trade.md#règles-de-croissance-des-arbres)
- [Propagation des fleurs](04-crafting-loot-and-trade.md#propagation-des-fleurs)
- [Portage](04-crafting-loot-and-trade.md#portage)
- [Portes appariées](04-crafting-loot-and-trade.md#portes-appariées)
- [Conversions par piston](04-crafting-loot-and-trade.md#conversions-par-piston)
- [Conversions d'objets dans le monde](04-crafting-loot-and-trade.md#conversions-dobjets-dans-le-monde)
- [Comportements de distributeur](04-crafting-loot-and-trade.md#comportements-de-distributeur)
- [Conversions par explosion](04-crafting-loot-and-trade.md#conversions-par-explosion)
- [Injections de butin](04-crafting-loot-and-trade.md#injections-de-butin)
- [Retrait de butin](04-crafting-loot-and-trade.md#retrait-de-butin)
- [Fonctions et conditions de butin ajoutées par RDPL](04-crafting-loot-and-trade.md#fonctions-et-conditions-de-butin-ajoutées-par-rdpl)
- [Aliments de reproduction](04-crafting-loot-and-trade.md#aliments-de-reproduction)
- [Butin des mobs](04-crafting-loot-and-trade.md#butin-des-mobs)
- [Butin des joueurs](04-crafting-loot-and-trade.md#butin-des-joueurs)
- [Objets liés à l'âme](04-crafting-loot-and-trade.md#objets-liés-à-lâme)
- [Variété alimentaire](04-crafting-loot-and-trade.md#variété-alimentaire)
- [Villageois et échanges](04-crafting-loot-and-trade.md#villageois-et-échanges)
- [Marchand itinérant](04-crafting-loot-and-trade.md#marchand-itinérant)

**Créatures et dangers**
- [Variantes d'entités](05-creatures-and-hazards.md#variantes-dentités)
  - [Fusées Ad Astra](05-creatures-and-hazards.md#fusées-ad-astra)
- [Modifier un mob existant](05-creatures-and-hazards.md#modifier-un-mob-existant)
- [Types d'entités](05-creatures-and-hazards.md#types-dentités)
- [Rangs de mobs](05-creatures-and-hazards.md#rangs-de-mobs)
- [Récompenses de santé maximale](05-creatures-and-hazards.md#récompenses-de-santé-maximale)
- [Ordres de travail](05-creatures-and-hazards.md#ordres-de-travail)
- [Expositions](05-creatures-and-hazards.md#expositions)

**Le monde**
- [Modèles de monde](06-the-world-1.md#modèles-de-monde)
- [Règles de jeu](06-the-world-1.md#règles-de-jeu)
- [Biomes](06-the-world-1.md#biomes)
- [Dimensions](06-the-world-1.md#dimensions)
  - [Planètes Ad Astra](06-the-world-1.md#planètes-ad-astra)
  - [Systèmes stellaires Ad Astra](06-the-world-1.md#systèmes-stellaires-ad-astra)
  - [Clés de carte (Ad Astra)](06-the-world-1.md#clés-de-carte-ad-astra)
  - [Stations spatiales Ad Astra](06-the-world-1.md#stations-spatiales-ad-astra)
- [Portails et passages](06-the-world-1.md#portails-et-passages)
- [Le monde profond](06-the-world-1.md#le-monde-profond)
- [Terres du ciel](06-the-world-1.md#terres-du-ciel)
- [Régions de grottes](06-the-world-2.md#régions-de-grottes)

**Générer le monde**
- [Entrées de worldgen](07-generating-the-world.md#entrées-de-worldgen)
- [Formes](07-generating-the-world.md#formes)
- [Propagations](07-generating-the-world.md#propagations)
- [Cartes de structures](07-generating-the-world.md#cartes-de-structures)
- [Structures qui réapparaissent](07-generating-the-world.md#structures-qui-réapparaissent)
- [Donjons procéduraux](07-generating-the-world.md#donjons-procéduraux)
- [Parcelles de village](07-generating-the-world.md#parcelles-de-village)
- [Cartes de plan des villes](07-generating-the-world.md#cartes-de-plan-des-villes)
- [Ville continue](07-generating-the-world.md#ville-continue)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Prégénération](07-generating-the-world.md#prégénération)

**Modes de jeu**
- [Introduction au monde](08-game-modes.md#introduction-au-monde)
- [Équipes](08-game-modes.md#équipes)
- [Score](08-game-modes.md#score)
- [Raids](08-game-modes.md#raids)
- [Cartes](08-game-modes.md#cartes)
- [Dialogues](08-game-modes.md#dialogues)
- [Dés et paquets](08-game-modes.md#dés-et-paquets)
- [Jeux de plateau](08-game-modes.md#jeux-de-plateau)

**Contrôle**
- [Scripts](09-control-1.md#scripts)
- [La couche de contrôle](09-control-1.md#la-couche-de-contrôle)
- [Ce que fait chaque groupe](09-control-1.md#ce-que-fait-chaque-groupe)

**Autres mods**
- [Intégration de Blast Plaster](10-other-mods.md#intégration-de-blast-plaster)
- [Fichiers de visualisation](10-other-mods.md#fichiers-de-visualisation)

**Référence**
- [Listes de valeurs](11-reference.md#listes-de-valeurs)
- [Clés de touche, de HUD et d'événement client](11-reference.md#clés-de-touche-de-hud-et-dévénement-client)
- [Liste des dossiers](11-reference.md#liste-des-dossiers)
- [Commandes](11-reference.md#commandes)
- [Bon à savoir](11-reference.md#bon-à-savoir)
- [Quand quelque chose ne fonctionne pas](11-reference.md#quand-quelque-chose-ne-fonctionne-pas)
- [Bonus : ajustements vanilla](11-reference.md#bonus--ajustements-vanilla)
- [Clés non reprises](11-reference.md#clés-non-reprises)

---

[Sommaire](../../HOWTO.md#français) · [Suivant →](01-getting-started.md)
