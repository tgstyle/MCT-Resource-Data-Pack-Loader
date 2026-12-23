[Sommaire](../../HOWTO.md#français) · [← Précédent](07-generating-the-world.md) · [Suivant →](09-control-1.md)

# Modes de jeu

## Introduction au monde

*modes de jeu*

`<namespace>/worldintro/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu. Chaque introduction livrée par un pack s'exécute, dans l'ordre des packs.

Affiche une suite de pages quand un joueur entre dans le monde, avant qu'il prenne le contrôle. Du texte défilant sur une image, un écran-titre, un diaporama, ou les trois à la suite.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Clé        | Requis | Valeur                                      | Défaut  | Rôle                                                                                                            |
| ---------- | ------ | ------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------- |
| `pages`    | oui    | liste de pages                              | aucun   | Affichées dans l'ordre. Un fichier sans page est refusé avec une erreur                                         |
| `once`     | non    | booléen                                     | `false` | `true` : jouer une fois par joueur et par monde au lieu de chaque connexion. `false` : jouer à chaque connexion |
| `music`    | non    | nom d'événement sonore                      | aucun   | Une piste pour toute la suite, lancée avec la première page                                                     |
| `requires` | non    | liste d'ids de mod ou de namespaces de pack | aucun   | L'introduction est ignorée à moins que tous soient présents                                                     |

### Pages

*introduction au monde*

| Clé           | Requis | Valeur                      | Défaut                       | Rôle                                                                                                                                                                                                                                                      |
| ------------- | ------ | --------------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | non    | `scroll` ou `static`        | `scroll`                     | Du texte qui bouge, ou du texte qui reste immobile jusqu'à ce que le joueur passe à la suite                                                                                                                                                              |
| `text`        | non    | chemin d'un fichier `.txt`  | aucun                        | Les mots. Omettez-le pour une page qui n'est que des images                                                                                                                                                                                               |
| `background`  | non    | chemin de texture           | le fond de terre en mosaïque | Un seul fond                                                                                                                                                                                                                                              |
| `backgrounds` | non    | liste de chemins de texture | aucun                        | Plusieurs, en alternance. S'ajoute à `background` si vous donnez les deux                                                                                                                                                                                 |
| `interval`    | non    | secondes                    | `5.0`                        | Combien de temps chaque fond est maintenu, quand il y en a plusieurs                                                                                                                                                                                      |
| `time`        | non    | secondes                    | calculé d'après le texte     | Combien de temps dure une page défilante, du début à la fin. Sur une page fixe, ou sur la dernière page de n'importe quelle sorte, c'est le délai avant que la page passe d'elle-même à la suite ; sans lui, elles attendent le bouton                    |
| `direction`   | non    | `up` ou `down`              | `up`                         | Dans quel sens voyage le texte défilant                                                                                                                                                                                                                   |
| `textScale`   | non    | nombre                      | `1.0`                        | Multiplie la taille de la police. Une page `static` adapte son texte à la largeur de l'écran, moins une marge de chaque côté, et quand il passerait encore sous les boutons, son texte est dessiné plus petit, jusqu'à la moitié, jusqu'à ce qu'il tienne |
| `settle`      | non    | booléen                     | `false`                      | `true` : terminer avec la dernière ligne centrée. `false` : la dernière ligne sort complètement de l'écran                                                                                                                                                |

### Texte et durée

*introduction au monde*

Les fichiers texte vont dans `assets/<namespace>/texts/*.txt`. Texte brut, un paragraphe par ligne, et les lignes vides sont conservées comme lignes vides. Un fichier `.md` est lu de la même façon, et l'un comme l'autre acceptent la mise en forme ci-dessous. `PLAYERNAME` est remplacé par le nom du joueur, la même substitution que celle du poème de fin vanilla.

`time` fixe la durée de la page, de sorte que la même page prend le même temps qu'elle contienne une ligne ou vingt. Réglez la vitesse de lecture d'après la quantité de texte que vous mettez sur la page. Omettez `time` et la page défile à la même vitesse que les crédits vanilla, où plus de texte prend simplement plus de temps.

### Mise en forme du texte

*introduction au monde*

Les textes d'introduction acceptent le Markdown. Un fichier sans marque s'affiche exactement comme du texte brut.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Marque        | Écrite sous la forme                                            | S'affiche comme                                                                                                                                                                                                                                                                                                                            |
| ------------- | --------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Titre         | `# `, `## `, `### ` en début de ligne                           | Gras et plus grand : deux fois, une fois et demie et une fois un quart la taille du texte, aligné comme le corps du texte                                                                                                                                                                                                                  |
| Gras          | `**text**`                                                      | La chasse grasse de la police                                                                                                                                                                                                                                                                                                              |
| Italique      | `*text*`                                                        | La chasse italique de la police                                                                                                                                                                                                                                                                                                            |
| Gras italique | `***text***`                                                    | La chasse grasse, penchée                                                                                                                                                                                                                                                                                                                  |
| Barré         | `~~text~~`                                                      | Barré                                                                                                                                                                                                                                                                                                                                      |
| Code          | `` `text` ``                                                    | Teinté d'aqua                                                                                                                                                                                                                                                                                                                              |
| Lien          | `[text](url)`                                                   | Le texte seul, souligné ; non cliquable                                                                                                                                                                                                                                                                                                    |
| Runique       | `{runic}text{/runic}`                                           | Le texte dans le chiffre runique, `resourcedatapackloader:rdpl_runic`, tandis que le reste de la ligne garde sa police ; le gras et l'italique à l'intérieur prennent les chasses grasse et italique du chiffre. Cela fonctionne dans les titres, les éléments de liste et les citations, et un `{runic}` non fermé s'affiche tel qu'écrit |
| Puce          | `- ` ou `* ` en début de ligne                                  | Une puce, avec les lignes de retour à la ligne indentées sous le texte ; deux espaces avant la marque l'imbriquent d'un niveau                                                                                                                                                                                                             |
| Numéroté      | `1. ` en début de ligne                                         | Le numéro tel qu'écrit, indenté de la même façon                                                                                                                                                                                                                                                                                           |
| Citation      | `> ` en début de ligne                                          | Indentée et atténuée                                                                                                                                                                                                                                                                                                                       |
| Filet         | `---` sur une ligne à lui seul                                  | Une ligne horizontale sur toute la largeur du texte                                                                                                                                                                                                                                                                                        |
| Image         | `![alt](namespace:textures/....png)` sur une ligne à elle seule | L'image, réduite à la largeur du texte en gardant ses proportions ; le texte alternatif s'affiche si elle ne peut pas être lue                                                                                                                                                                                                             |
| Échappement   | `\` devant une marque, par ex. `\*`                             | La marque comme simple caractère                                                                                                                                                                                                                                                                                                           |

Les tableaux et les blocs de code délimités (entre des lignes ```) sont dessinés en texte brut, marques comprises. Le temps calculé d'une page défilante et la réduction d'une page fixe pour tenir comptent tous deux la hauteur mise en page, images comprises. Les titres et lignes de carte, les messages Says et les notes d'accueil et de retenue acceptent les marques en ligne du gras au runique, une ligne chacun.

### Déroulement du jeu

*introduction au monde*

Une page défilante passe à la suivante quand son temps est écoulé. La dernière page n'avance jamais d'elle-même, elle attend. En bas se trouvent **Page suivante** et **Tout passer**, ou un unique **Continuer vers le monde** sur la dernière page. Échap fait la même chose que Tout passer. Les pages fixes centrent chaque ligne. Les pages défilantes gardent une colonne fixe, à la manière des crédits.

En solo, le monde se met en pause derrière l'introduction, de sorte que rien ne s'approche du joueur pendant qu'il lit. La seule exception est un terrain encore en cours de création à l'ouverture de l'introduction : la création se poursuit alors derrière les pages, et le joueur reste retenu en spectateur jusqu'à ce qu'il continue vers le monde, même si l'exécution se termine avant. Sur un serveur, le monde continue de tourner, et un client vanilla ne voit jamais l'introduction et se connecte normalement. Le message d'accueil attend que les pages soient fermées, pour ne pas être perdu derrière elles.

`once` est mémorisé dans les données sauvegardées du joueur et survit à la mort. `/rdplserver intro` l'efface pour celui qui la lance, de sorte que l'introduction se rejoue à sa prochaine connexion. Elle ne se rejoue pas sur-le-champ, ce qui évite d'en faire un moyen de retourner à la séquence d'entrée au milieu d'une partie.

Les fonds sont étirés pour remplir la fenêtre : une image 16:9 convient donc à une fenêtre 16:9 et une image carrée paraît écrasée. Recadrez l'image à la bonne forme plutôt que de compter sur l'ajustement. `music` accepte n'importe quel événement sonore enregistré, vanilla ou ajouté par votre propre pack via `sounds`. Elle ne boucle pas : une piste courte se termine donc et laisse le silence derrière elle.

Si plusieurs packs livrent une introduction, leurs pages s'enchaînent dans l'ordre des packs au lieu qu'une seule l'emporte. Conditionnez-les avec `requires` si vous n'en voulez qu'une.

## Équipes

*modes de jeu*

`<namespace>/teams/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Chaque fichier est un camp.

Un camp est une vraie équipe du tableau des scores du jeu lui-même : `/team list` la voit, elle garde ses membres à travers une sauvegarde et un rechargement, et un client sans ce mod affiche les couleurs et les noms exactement comme pour n'importe quelle équipe vanilla. L'appartenance se fait par nom : tout ce qui a un nom ou un UUID peut donc être dans un camp, qu'il s'agisse d'un joueur, d'un zombie, d'un villageois, d'un support d'armure.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "prefix": "[R] ",
  "suffix": "!",
  "scoreboard": true,
  "friendlyFire": false,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "always",
  "deathMessages": "always",
  "collision": "always",
  "joinable": false,
  "balance": false,
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }, { "item": "minecraft:iron_sword", "unbreakable": true }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "spawn": "0,64,0",
  "lead": "topScore",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You are the current round leader",
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5 }
}
```

### Le camp

*équipes*

| Réglage       | Type    | Défaut            | Rôle                                                                                                                                                                                                                                                                                      |
| ------------- | ------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texte   | le nom du fichier | Le nom de l'équipe sur le tableau des scores, de 1 à 16 caractères. C'est ce qu'utilisent `/team` et les autres fichiers                                                                                                                                                                  |
| `displayName` | texte   | le nom            | Ce qui est montré aux joueurs à la place du nom                                                                                                                                                                                                                                           |
| `color`       | texte   | `white`           | L'une des seize couleurs de texte. Elle teinte le nom au-dessus de la tête et sert de clé aux emplacements de barre latérale par équipe                                                                                                                                                   |
| `prefix`      | texte   | vide              | Placé devant le nom d'un membre, après la couleur                                                                                                                                                                                                                                         |
| `suffix`      | texte   | vide              | Placé après le nom d'un membre                                                                                                                                                                                                                                                            |
| `scoreboard`  | booléen | `true`            | `true` : le camp existe comme équipe sur le tableau des scores du jeu. `false` : il n'aligne aucune équipe : ses mobs portent à la place la couleur du camp dans leur nom, rien ne les empêche de se battre entre eux, et aucun point ne lui est attribué, puisque le score va à l'équipe |

Un camp n'est aligné que là où un pack en demande un : sans dossier `teams` nulle part, le mod n'ajoute aucune équipe, n'écoute rien et ne propose pas la commande. Un opérateur de serveur qui modifie un fichier peut lancer `/rdplserver reload` pour aligner le changement dans le monde en cours sans redémarrer.

### Combat et visibilité

*équipes*

| Réglage                 | Type    | Défaut         | Rôle                                                                                                                                                                                                       |
| ----------------------- | ------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | booléen | `false`        | `true` : les membres peuvent se blesser entre eux. `false` : ils ne le peuvent pas. C'est aussi le défaut de `mobFriendlyFire`                                                                             |
| `mobFriendlyFire`       | booléen | `friendlyFire` | `true` : les mobs d'un camp peuvent blesser leur propre camp avec des explosions et du TNT lancé, ce que le jeu seul n'empêche jamais, et les choses restent comme le jeu les a. `false` : épargne le camp |
| `seeFriendlyInvisibles` | booléen | `true`         | `true` : les membres se voient entre eux lorsqu'ils sont invisibles. `false` : ils ne se voient pas                                                                                                        |
| `nameTags`              | texte   | `always`       | `always`, `never`, `hideForOtherTeams` ou `hideForOwnTeam`, quelle que soit la casse                                                                                                                       |
| `deathMessages`         | texte   | `always`       | Les mêmes quatre mots, pour savoir qui est informé quand un membre meurt                                                                                                                                   |
| `collision`             | texte   | `always`       | `always`, `never`, `pushOtherTeams` ou `pushOwnTeam`, quelle que soit la casse                                                                                                                             |

### Qui rejoint

*équipes*

| Réglage         | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | liste   | vide    | Ids d'entités dont chaque apparition rejoint ce camp, comme `minecraft:zombie` ou l'une des vôtres                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `players`       | liste   | vide    | Noms de joueurs qui rejoignent ce camp à leur connexion                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `spawnBox`      | liste   | aucun   | Six nombres entiers, x y z à x y z. Tout ce qui apparaît à l'intérieur rejoint le camp, et les coins peuvent être donnés dans un sens ou dans l'autre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `joinable`      | booléen | `true`  | `true` : un joueur peut rejoindre avec `/rdplserver team join`. `false` : aucun joueur ne peut le rejoindre. Mettez-le à `false` pour un camp réservé aux mobs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `balance`       | booléen | `false` | `true` : `/rdplserver team join` sans nom peut placer un joueur ici. Parmi les camps qui l'autorisent, celui qui compte le moins de joueurs est choisi. `false` : il ne place jamais un joueur ici                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `picks`         | nombre  | `0`     | Combien de membres ce camp tire au hasard. À chaque ouverture de manche, le camp laisse son dernier tirage retourner là où il se tenait et tire à nouveau parmi tout ce que nomme `picksFrom` ; entre deux tirages, une connexion ou une apparition issue de ce vivier remplit aussitôt une place vide. Un joueur parmi tous, dans un camp à lui seul, voilà à quoi cela sert                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `picksFrom`     | liste   | vide    | De quoi le tirage est fait : `players` pour tous les joueurs en ligne, et des ids d'entités pour chaque mob vivant de cette sorte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `standIn`       | objet   | aucun   | Un mob qui tient le camp tant qu'aucun joueur n'y est : `{ "entity": "mypack:herobrine", "at": "23,31,0" }` maintient en vie une entité de ce type à cet endroit de l'Overworld, l'invoquant quand elle manque, et la retire dès qu'un joueur rejoint le camp : une partie se joue ainsi contre l'IA jusqu'à ce qu'un joueur prenne le rôle. Vérifié toutes les cinq secondes ; l'endroit doit être en terrain chargé. Dans un jeu avec hall d'attente (`opens.by: leader`), un remplaçant n'est invoqué que pendant que le hall attend et à l'ouverture de la manche : celui qui tombe reste donc disparu pendant le reste de la manche et sa fin, jusqu'à ce que tout le monde soit de retour dans le hall ; sans hall, un remplaçant tombé n'est pas remplacé pendant qu'une manche qui se termine sur `ends.lastStanding` se déroule |
| `adoptsOutside` | booléen | `false` | `true` : un membre placé de ce côté en dehors de RDPL, par `/scoreboard teams join` ou une fonction, est repéré dans la seconde et traité comme s'il avait rejoint par RDPL : il reçoit les `gives` du camp, prend sa place pour une avance `first` et est prévenu s'il mène. Les membres déjà présents dans le camp au chargement du monde ne reçoivent plus rien. `false` : seul un ajout par RDPL produit ces effets                                                                                                                                                                                                                                                                                                                                                                                                                  |

Trois façons de rejoindre, et un camp peut toutes les utiliser. `entities` nomme des ids d'entités, et tout ce qui est de ce type rejoint à son apparition, ce qui permet à un pack de donner des camps aux mobs sans toucher aux mobs. `spawnBox` revendique un coin du monde, et tout ce qui apparaît à l'intérieur rejoint, ce qui convient à une arène où les deux camps utilisent le même mob. `players` nomme directement des joueurs. Au-delà, un joueur peut rejoindre avec `/rdplserver team join <name>` sauf si le camp met `joinable` à false, et partir avec `/rdplserver team leave`.

### Kit de départ et point d'apparition

*équipes*

| Réglage             | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                              |
| ------------------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`             | liste   | vide    | Objets placés dans l'inventaire d'un joueur quand il rejoint le camp, un nom d'objet pour un seul ou `{ "item", "count", "unbreakable" }` pour plusieurs, ou pour un qui ne s'use jamais, dans n'importe quel emplacement libre et jetés à ses pieds s'il n'y en a pas. Redistribués après une réinitialisation qui vide les inventaires (`resetClearsInventory`) |
| `gives.unbreakable` | booléen | `false` | `true` : dans la forme objet d'une entrée de `gives`, l'objet ne s'use jamais. `false` : l'objet s'use normalement                                                                                                                                                                                                                                                |
| `spawn`             | texte   | aucun   | `x,y,z` dans l'Overworld où les joueurs du camp sont placés à l'ouverture d'une manche, pour que chaque camp démarre sur son propre terrain ; sans lui, ils restent là où la réinitialisation ou le hall les a laissés                                                                                                                                            |

### Le chef

*équipes*

`leadRuns` accepte aussi la forme objet. Son `runs` nomme la fonction, et `scriptFile` ou `script`, `args` et `include` se trouvent à côté, dans le même objet. La fonction s'exécute d'abord, puis le script. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Réglage    | Type  | Défaut                             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------- | ----- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lead`     | texte | `none`                             | Comment le chef du camp est choisi : `none` ; `first` pour celui qui a rejoint le camp le plus tôt parmi ceux en ligne, de sorte que le rôle descend l'ordre d'arrivée quand l'un est absent et revient avec lui ; ils sont prévenus à leur arrivée, après l'introduction et toute retenue, et de nouveau quand il leur échoit ; `topScore` pour celui qui est le plus haut sur l'objectif que nomme `leadOn` ; `appointed` pour le joueur que nomme `leadIs` ; `vote` pour celui pour qui les membres votent ; ou `claim` pour celui qui le réclame le premier. Un chef est une étiquette et une couleur, rien de plus : il n'accorde aucun pouvoir, de sorte qu'un chef qui se déconnecte ne casse rien |
| `leadOn`   | texte | vide                               | Avec `topScore`, l'objectif selon lequel les membres sont classés. Il est recalculé à chaque lecture, de sorte qu'il suit le score                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `leadIs`   | texte | vide                               | Avec `appointed`, le joueur qui dirige                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `leadSays` | texte | `You are the current round leader` | Dit à un joueur quand le rôle de chef lui échoit : à son arrivée dans un camp qu'il dirige, quand il le réclame, ou quand un chef `first` lui passe le relais, auquel cas il indique qui est parti. `{side}` est le nom affiché du camp ; vide, rien n'est dit                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `leadRuns` | texte | vide                               | Une fonction, `namespace:path`, exécutée une fois à chaque passage du rôle de chef à un joueur : le premier chef, et chaque passation ensuite. Elle s'exécute en tant que chef, à sa position, avec la permission qu'a une fonction récompensant un advancement, de sorte que `@s` est le chef. Vérifié chaque seconde ; pour un chef hors ligne, elle s'exécute à sa prochaine connexion. Un redémarrage décide du chef à nouveau                                                                                                                                                                                                                                                                        |

### Tomber à terre

*équipes*

| Réglage         | Type                    | Défaut                                                                          | Rôle                                                                                                                                                                                                                                                                                                                                                                 |
| --------------- | ----------------------- | ------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | nombre                  | `0`                                                                             | Combien de temps, en secondes, un joueur de ce camp reste à terre avant de se vider de son sang. `0`, ou l'absence de l'objet `down`, désactive la fonction : les joueurs du camp meurent comme d'habitude et rien n'est écouté. Se vider de son sang est une vraie mort, donc le score, l'élimination et le butin interviennent alors, et non quand le joueur tombe |
| `reviveSeconds` | nombre                  | `5`                                                                             | Combien de temps un coéquipier qui n'est pas à terre doit rester à moins de 2 blocs du joueur à terre, accroupi, pour le réanimer. La progression repart de zéro s'il cesse de s'accroupir ou s'éloigne                                                                                                                                                              |
| `says`          | texte                   | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Dit au joueur quand il tombe. `{seconds}` est le temps avant la mort. Vide ne dit rien                                                                                                                                                                                                                                                                               |
| `revivedSays`   | texte                   | `You were revived`                                                              | Dit au joueur quand un coéquipier le réanime. Vide ne dit rien                                                                                                                                                                                                                                                                                                       |
| `bleedOutAs`    | `outOfWorld` ou `cause` | `outOfWorld`                                                                    | Comment meurt un joueur quand le temps est écoulé. `outOfWorld` est la simple hémorragie. `cause` tue avec les dégâts qui l'ont mis à terre, de sorte que le message de mort, les objets lâchés et tout script `player_death` voient le tueur et le type de dégâts d'origine. La cause n'est gardée qu'en mémoire                                                    |

Un membre d'un camp doté de `down` tombe à terre au lieu de mourir : il est maintenu à 1 point de vie, ne peut ni bouger ni sauter (il est descendu de toute monture et remis là où il est tombé s'il bouge, et la Lenteur au maximum le signale), brille, ne subit aucun dégât sauf celui du vide, de `/kill` et du saignement, et ne peut ni attaquer, ni utiliser d'objets, ni cliquer sur des blocs ou des entités. Le vide et `/kill` tuent sur le coup un joueur qui n'est pas à terre, et le saignement compte comme un kill de l'ennemi qui l'a mis à terre. Un joueur réanimé revient avec la moitié de sa santé maximale. Les joueurs sans camp meurent comme d'habitude et les mobs ne sont pas touchés. L'état n'existe qu'en mémoire : un joueur qui se déconnecte à terre meurt, et un serveur qui s'arrête alors que quelqu'un est à terre le ramène à 1 point de vie, sans les effets. Les messages s'affichent comme les cartes `rdpl:downed` et `rdpl:revived`

Quand une manche se termine ou est réinitialisée, tous ceux qui sont à terre sont relevés aussitôt : les effets disparaissent et ils retrouvent toute leur santé.

### Blocs possédés

*équipes*

Un bloc posé par un joueur peut appartenir à l'équipe du joueur ou au joueur lui-même. Les blocs possédés sont la base sur laquelle reposent les revendications et les raids ; à eux seuls, ils ne changent rien de visible pour un joueur. Les clés vont dans `settings` d'un modèle de monde, et `control.ownership` de la configuration décide si elles sont lues ([La couche de contrôle](09-control-1.md#la-couche-de-contrôle)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Réglage            | Type   | Défaut       | Rôle                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | liste  | vide         | Blocs possédés par celui qui les pose : `modid:name`, `modid:*` pour chaque bloc d'un mod, ou `*` pour chaque bloc. La correspondance se fait par nom, jamais par meta. Vide ne possède rien, et la fonction ne fait aucun travail                                                                                                                                            |
| `who`              | texte  | `team`       | `team` ne possède un bloc que si celui qui le pose est dans une équipe, et le donne à l'équipe ; `teamOrPlayer` donne le bloc à celui qui le pose s'il n'a pas d'équipe ; `player` le donne toujours à celui qui le pose                                                                                                                                                      |
| `onJoinTeam`       | texte  | `keep`       | Les blocs propres d'un joueur quand il rejoint une équipe : `keep` les lui laisse, `move` les remet à l'équipe                                                                                                                                                                                                                                                                |
| `onDissolve`       | texte  | `keep`       | Les blocs d'une équipe quand elle est retirée du tableau des scores : `keep` les laisse à l'équipe disparue, donc ils n'appartiennent à personne ; `release` retire la possession ; `remove` retire les blocs du monde                                                                                                                                                        |
| `removeAs`         | texte  | `drop`       | Avec `remove` : `drop` casse les blocs avec leurs objets, `vanish` les transforme en air                                                                                                                                                                                                                                                                                      |
| `dissolvePerTick`  | nombre | `64`         | Blocs possédés libérés ou retirés par tick, tous chunks confondus, balayage compris (1 à 100000)                                                                                                                                                                                                                                                                              |
| `checkTicks`       | nombre | `20`         | Fréquence, en ticks, de vérification du tableau des scores pour les équipes retirées (1 à 1200)                                                                                                                                                                                                                                                                               |
| `teamSource`       | texte  | `scoreboard` | D'où vient une équipe : `scoreboard` prend les équipes du tableau des scores, `ftb` prend à la place l'équipe FTB Teams du joueur. `ftb` demande FTB Teams ; sans lui, le tableau des scores est utilisé et une ligne est journalisée au démarrage du serveur                                                                                                                 |
| `onFtbTeamDeleted` | texte  | `follow`     | Lu seulement avec `teamSource` `ftb` : ce qui arrive aux blocs d'un groupe FTB supprimé. `follow` fait ce que fait `onDissolve` ; `keep`, `release` et `remove` prennent les mêmes valeurs que `onDissolve`, pour les groupes FTB seulement                                                                                                                                   |
| `ftbMirror`        | texte  | `warn`       | Avec `team_sync_enabled` activé sur `scoreboard_team` dans FTB Teams, FTB retire à la connexion les joueurs des équipes de scoreboard du pack pour les placer dans des équipes `ftbteams-`. `warn` le consigne au démarrage du serveur quand le pack définit des équipes ; `packWins` remet en plus le joueur dans son équipe du pack après le traitement de connexion de FTB |

Un bloc reste possédé tant que le même bloc est toujours là. Un bloc cassé, explosé, remplacé, poussé par un piston ou modifié par une commande perd son propriétaire. Quand une équipe disparaît, ses blocs sont libérés ou retirés chunk par chunk, au fil du chargement des chunks ; ceux des chunks que personne ne visite attendent donc d'être chargés. `/rdplserver ownership sweep` parcourt chaque chunk sauvegardé et termine le travail.

### Chunks revendiqués

*équipes*

Une équipe ou un joueur peut revendiquer des chunks de terrain. Un chunk revendiqué reste à son propriétaire jusqu'à ce qu'il soit libéré, et les protections ci-dessous décident de ce que les autres peuvent y faire. Si `methods` est vide, rien ne peut être revendiqué et rien de cette section ne fonctionne. Les clés vont dans `settings` d'un modèle de monde, et `control.claims` de la configuration décide si elles sont lues ([La couche de contrôle](09-control-1.md#la-couche-de-contrôle)). Une revendication protège chaque bloc qu'elle contient, possédé ou non ; les blocs possédés sont suivis à part.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner"
  }
}
```

| Réglage                  | Type    | Défaut        | Rôle                                                                                                                                                                                                                                                                                          |
| ------------------------ | ------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | liste   | vide          | Comment une revendication peut être faite : `command` pour les formes de `/rdplserver claim`, `item` pour l'objet de revendication, `block` pour le bloc de revendication. N'importe quel mélange. Vide signifie que rien ne peut être revendiqué                                             |
| `claimWho`               | texte   | `team`        | À qui appartient une revendication. `team` la donne à l'équipe de celui qui revendique et exige une équipe ; `teamOrPlayer` la donne à celui qui revendique sans équipe ; `player` la donne toujours à celui qui revendique                                                                   |
| `commandRadius`          | nombre  | `3`           | Le plus grand nombre de chunks, dans chaque sens, que `/rdplserver claim <radius>` peut prendre (0 à 64)                                                                                                                                                                                      |
| `commandLevel`           | nombre  | `0`           | Le niveau de permission que demandent les commandes claim, unclaim et claims. 0 veut dire tout le monde (0 à 4)                                                                                                                                                                               |
| `opLevel`                | nombre  | `2`           | Le niveau de permission qui peut agir sur les revendications d'un autre propriétaire, et contourne les limites ci-dessous pour `claim for` (0 à 4)                                                                                                                                            |
| `item`                   | texte   | vide          | L'objet de revendication, sous la forme `modid:name`. Vide veut dire pas d'objet de revendication                                                                                                                                                                                             |
| `itemConsume`            | booléen | `false`       | `true` : chaque chunk revendiqué consomme un objet de revendication, et libérer un chunk n'en rend aucun. `false` : revendiquer ne consomme aucun objet de revendication                                                                                                                      |
| `block`                  | texte   | vide          | Le bloc de revendication, sous la forme `modid:name`. Vide veut dire pas de bloc de revendication                                                                                                                                                                                             |
| `blockRadius`            | nombre  | `0`           | Combien de chunks, dans chaque sens, prend un bloc de revendication posé. 0 ne prend que son propre chunk (0 à 64)                                                                                                                                                                            |
| `blockOverlap`           | texte   | `refuse`      | Ce que fait un bloc de revendication quand son carré touche un chunk d'un autre propriétaire. `refuse` annule la pose ; `skip` ne prend que les chunks libres                                                                                                                                 |
| `claimCheckTicks`        | nombre  | `100`         | Fréquence, en ticks, de vérification des blocs de revendication chargés, pour voir s'ils ont été cassés ou déplacés (1 à 1200)                                                                                                                                                                |
| `limitMode`              | texte   | `flat`        | `flat` donne `limit` à chacun ; `perMember` donne `limitPerMember` à chaque membre de l'équipe ; `score` lit l'objectif du tableau des scores `limitScore`                                                                                                                                    |
| `limit`                  | nombre  | `16`          | Le plus grand nombre de chunks que chaque revendiquant peut détenir en mode `flat`. 0 signifie aucune revendication pour ce propriétaire                                                                                                                                                      |
| `limitPerMember`         | nombre  | `4`           | Les chunks que chaque membre de l'équipe ajoute en mode `perMember`. Un joueur seul compte comme un membre                                                                                                                                                                                    |
| `limitScore`             | texte   | vide          | L'objectif qui porte la limite de chaque revendiquant en mode `score`. La limite d'une équipe est la somme des scores de ses membres                                                                                                                                                          |
| `mustTouch`              | booléen | `false`       | `true` : un nouveau chunk doit partager un bord avec un chunk que le propriétaire possède déjà, sauf la première revendication du propriétaire. `false` : un nouveau chunk peut rester à l'écart des chunks du propriétaire                                                                   |
| `minDistance`            | nombre  | `0`           | Le moins de chunks qu'une nouvelle revendication laisse entre elle et la revendication d'un autre propriétaire. 0 autorise le contact                                                                                                                                                         |
| `spawnRadius`            | nombre  | `0`           | Aucune revendication à moins de ce nombre de chunks du point d'apparition de la dimension (0 à 64)                                                                                                                                                                                            |
| `dimensions`             | liste   | vide          | Les identifiants de dimensions où les revendications fonctionnent. Vide veut dire toutes les dimensions                                                                                                                                                                                       |
| `dimensionsAreBlacklist` | booléen | `false`       | `true` : les revendications ne fonctionnent pas dans `dimensions`. `false` : elles ne fonctionnent que dedans                                                                                                                                                                                 |
| `orphanAccess`           | texte   | `locked`      | Terrain dont le propriétaire a disparu. `locked` tient tout le monde à l'écart sauf les ops ; `open` laisse entrer tout le monde et ignore les protections là-bas, tandis que le chunk reste pris                                                                                             |
| `fakePlayers`            | texte   | `deny`        | Si les faux joueurs, comme les machines, peuvent agir dans les revendications d'autrui. `deny` les en empêche ; `allow` le permet ; `owner` le permet à un faux joueur dont l'UUID est membre du propriétaire de la revendication. Un joueur sans connexion compte comme faux, comme dans FTB |
| `fakePlayerBlocks`       | texte   | `source`      | Blocs posés par un faux joueur : `source` les possède selon la source d'équipe (un groupe FTB pour l'UUID d'un membre) ; `none` ne leur donne aucun propriétaire, quelle que soit la source                                                                                                   |
| `ftbAllies`              | texte   | `none`        | `ally` permet aux alliés d'un groupe FTB d'agir dans les revendications que ce groupe possède, comme ses membres. Nécessite `teamSource` `ftb`                                                                                                                                                |
| `ftbClaimsOnRdpl`        | texte   | `allow`       | `deny` empêche FTB Chunks de revendiquer un chunk que détient ou nettoie encore une revendication RDPL, ou un chunk situé dans une dimension où les revendications RDPL ne fonctionnent pas                                                                                                   |
| `dissolveOnFtbLand`      | texte   | `purge`       | Avec `remove`, `skip` annule un nettoyage en attente d'un chunk que FTB Chunks a revendiqué depuis, et laisse ses blocs intacts                                                                                                                                                               |
| `denyMessage`            | booléen | `true`        | `true` : un joueur arrêté par une revendication en est informé, au plus une fois par seconde. `false` : aucun message n'est envoyé                                                                                                                                                            |
| `protectBreak`           | booléen | `false`       | `true` : les autres ne peuvent pas casser de blocs, ni frapper des cadres d'objet, des tableaux ou des supports d'armure, dans une revendication. `false` : ils le peuvent                                                                                                                    |
| `protectPlace`           | booléen | `false`       | `true` : les autres ne peuvent pas poser de blocs, ni remplir des seaux, dans une revendication. `false` : ils le peuvent                                                                                                                                                                     |
| `protectUse`             | booléen | `false`       | `true` : les autres ne peuvent pas utiliser les blocs que nomme `useBlocks`, sauf si `useExceptions` le permet, ni ouvrir l'inventaire d'une entité dans une revendication. `false` : ils peuvent utiliser ces blocs et ouvrir l'inventaire d'une entité dans une revendication               |
| `useBlocks`              | liste   | `*`           | Les blocs que `protectUse` interdit aux autres, sous la forme `modid:name`, `modid:*`, ou `*` pour chaque bloc                                                                                                                                                                                |
| `useExceptions`          | liste   | vide          | Les blocs que `protectUse` laisse tout de même utiliser aux autres, écrits comme `useBlocks`                                                                                                                                                                                                  |
| `protectExplosions`      | booléen | `false`       | `true` : les explosions ne détruisent pas de blocs dans une revendication. `false` : elles en détruisent                                                                                                                                                                                      |
| `protectMobGriefing`     | booléen | `false`       | `true` : un mob qui se tient dans une revendication ne peut pas modifier ses blocs, comme un enderman qui en prend un ou un zombie qui casse une porte. `false` : il le peut                                                                                                                  |
| `protectFluids`          | booléen | `false`       | `true` : les fluides n'entrent pas dans une revendication depuis un terrain tenu par quelqu'un d'autre. `false` : ils y entrent                                                                                                                                                               |
| `protectPistons`         | booléen | `false`       | `true` : les pistons ne peuvent pousser des blocs ni dans une revendication ni hors d'elle, depuis l'extérieur. `false` : ils le peuvent                                                                                                                                                      |
| `protectFire`            | booléen | `false`       | `true` : le feu ne se propage pas dans une revendication depuis l'extérieur, et ne brûle pas ses blocs. `false` : il le fait                                                                                                                                                                  |
| `mobGriefingAt`          | texte   | `mob`         | Où `protectMobGriefing` regarde. `mob` : sur le bloc où se tient le mob. `block` : sur le bloc sur lequel il travaille, comme un mob qui creuse ou un pillard qui brise une porte. `either` : les deux. Le travail sur l'enclume et le ramassage par les mobs suivent la même règle           |
| `mobGriefingOwners`      | booléen | `false`       | `true` : un mob dont l'équipe du scoreboard possède la revendication peut tout de même modifier ses blocs. `false` : les mobs du propriétaire sont refusés comme les autres                                                                                                                   |
| `protectGrowth`          | booléen | `false`       | `true` : un arbre qui pousse depuis une règle `tree_growth` évite chaque bloc qui tomberait dans une revendication détenue par quelqu'un d'autre, ou que la règle `place` d'une zone refuse. `false` : les arbres poussent dans n'importe quelle revendication                                |
| `protectMobSpawning`     | booléen | `false`       | `true` : les mobs hostiles n'apparaissent pas dans une revendication. Un générateur n'est retenu que lorsque `gateSpawners` vaut `true`. `false` : ils apparaissent comme avant                                                                                                               |
| `gateSpawners`           | booléen | `false`       | `true` : les générateurs obéissent aussi aux conditions d'apparition, aux verrous d'apparition et à `protectMobSpawning`. `false` : un générateur les ignore                                                                                                                                  |
| `protectPvp`             | booléen | `false`       | `true` : les joueurs ne peuvent pas se blesser entre eux dans une revendication. Les membres du propriétaire ne sont pas exemptés les uns des autres. `false` : ils peuvent se blesser entre eux                                                                                              |
| `protectStorageMobs`     | booléen | `false`       | `true` : les autres ne peuvent pas ouvrir le stockage d'un mob situé dans une revendication en cliquant dessus accroupi, ni y verser un seau. Les membres du propriétaire et les ops passent. `false` : les autres le peuvent                                                                 |
| `message`                | booléen | `false`       | `true` : un joueur qui franchit le bord d'une revendication est informé à qui appartient le terrain. `false` : il n'est informé de rien                                                                                                                                                       |
| `messageWilderness`      | booléen | `false`       | `true` : un joueur qui passe d'une revendication à un terrain non revendiqué en est informé aussi. `false` : il n'est informé de rien                                                                                                                                                         |
| `claimOnDissolve`        | texte   | `keep`        | Ce qui arrive aux revendications d'un propriétaire dissous. `keep` les laisse au propriétaire disparu ; `release` les rend libres ; `remove` reprend le terrain et annule ce qui y a été construit                                                                                            |
| `restore`                | booléen | `false`       | `true` : avec `remove`, un chunk est d'abord remis dans son état d'origine à partir de la copie vierge, là où la copie le couvre. `false` : aucun chunk n'est remis depuis la copie                                                                                                           |
| `regenerate`             | booléen | `false`       | `true` : avec `remove`, un chunk que la restauration ne couvre pas est régénéré à partir de la graine du monde. `false` : aucun chunk n'est régénéré                                                                                                                                          |
| `restorePerTick`         | nombre  | `1`           | Combien de sections sont restaurées ou régénérées à chaque tick, tous chunks confondus (1 et plus)                                                                                                                                                                                            |
| `movePlayers`            | booléen | `true`        | `true` : les joueurs se trouvant dans un chunk sur le point d'être restauré ou régénéré en sont d'abord sortis. `false` : ils n'en sont pas sortis                                                                                                                                            |
| `entities`               | texte   | `keep`        | Ce qui arrive aux entités d'un chunk restauré ou régénéré. `keep` les laisse ; `remove` retire toute entité qui n'est pas un joueur                                                                                                                                                           |
| `ftbPolicy`              | texte   | `independent` | Comment les revendications se placent à côté de celles de FTB Chunks : `independent` les ignore ; `yield` laisse les chunks de FTB à FTB ; `exclusive` refuse les revendications RDPL tant que des revendications FTB sont actives                                                            |

**Revendiquer.** `command` liste les formes de `/rdplserver claim`, et seulement quand il figure dans `methods`. `item` revendique le chunk sur lequel il est utilisé, ou le chunk où se tient le joueur quand il est utilisé dans les airs, et s'accroupir avec libère la revendication. `block` revendique le chunk d'un bloc de revendication posé, ou chaque chunk d'un carré de `blockRadius` autour de lui, et casser le bloc libère exactement les chunks qu'il a créés. Tout membre d'une équipe peut revendiquer et libérer pour elle, puisque les équipes du tableau des scores n'ont pas de chef.

**Limites.** Une nouvelle revendication est vérifiée dans cet ordre, et la première vérification en échec donne son unique message : dimension, rayon du point d'apparition, prise par un autre propriétaire, chunk encore en cours de nettoyage, limite, `mustTouch`, `minDistance`. Les ops qui revendiquent avec `claim for` passent outre la limite, `mustTouch`, `minDistance` et `spawnRadius`. Une limite de 0 signifie aucune revendication pour ce propriétaire.

**Protection.** Un membre du propriétaire de la revendication passe, de même qu'un op de niveau `opLevel` ou plus. Chaque clé `protect*` est un gestionnaire distinct de l'événement du jeu, à priorité normale, si bien qu'un refus de FTB Chunks passe en premier et qu'un seul message s'affiche. `protectPlace` couvre aussi les formes de pose et d'usage de seau par les entités ; `protectUse` couvre aussi les cadres d'objet et les supports d'armure. Les entonnoirs, distributeurs et autres machines qui déplacent des objets sans joueur ne sont pas arrêtés, pas plus qu'un mod qui modifie des blocs par un appel direct. Les mobs situés hors d'une revendication qui y pénètrent par effraction ne sont pas couverts par `protectMobGriefing`.

**Messages d'entrée et de sortie.** Avec `message`, un joueur qui franchit le bord d'une revendication vers une autre appartenance voit s'afficher sur la barre d'action `Entering <owner>'s land` ou `Leaving <owner>'s land`, en vert pour un membre, en rouge pour les autres et en jaune pour un terrain sans plus de propriétaire. `messageWilderness` ajoute `Wilderness` quand un joueur passe d'une revendication à un terrain non revendiqué. Les téléportations et les réapparitions comptent comme un franchissement à la vérification suivante.

**Dissolution.** Quand une équipe est retirée du tableau des scores, ou qu'un groupe FTB est supprimé avec `onFtbTeamDeleted`, `claimOnDissolve` décide de ses revendications. `keep` les laisse tenues par le propriétaire disparu, si bien que `orphanAccess` décide qui peut entrer. `release` les libère aussitôt, et les blocs possédés du terrain suivent `onDissolve`. `remove` les libère aussitôt, puis traite chaque chunk dans l'ordre : restauration, si `restore` vaut `true` et que la copie vierge couvre le chunk ; régénération, si `regenerate` vaut `true` ; sinon seuls les blocs possédés sont retirés, comme l'indique `removeAs`. La restauration lit la copie vierge conservée dans `rdpl-pristine/<world>`, à côté de la sauvegarde. La régénération reconstruit la forme du relief à partir de la graine seule, sans arbres, minerais ni structures ; un résultat fidèle exige donc une restauration sur une zone prégénérée. Restauration et régénération remplacent chaque bloc du chunk, quel qu'en soit l'auteur. Le travail est différé : un chunk est mis en file quand il se charge, `restorePerTick` sections sont traitées à chaque tick, et un chunk où se trouve un joueur attend, sauf si `movePlayers` déplace le joueur vers le lieu sûr le plus proche hors de tous les chunks en attente. `entities` décide si les mobs, objets et véhicules d'un chunk restauré restent en place.

**FTB Chunks et `no_wilderness`.** Avec `no_wilderness=true` dans FTB Chunks, FTB cesse aussi de construire dans les chunks que seule une revendication RDPL détient, car FTB les voit comme non revendiqués. Mettez-la à `false`, ou utilisez `ftbPolicy` `yield` et laissez les joueurs revendiquer avec FTB Chunks.

**FTB Chunks.** `ftbPolicy` se lit à part, et les revendications de RDPL et celles de FTB Chunks sont des registres distincts. `independent` (la valeur par défaut) ignore celles de FTB. `yield` refuse une revendication sur un chunk que FTB détient et laisse la protection de ce chunk à FTB, si bien qu'une revendication faite avant que FTB ne prenne le chunk cesse de protéger tant que FTB le détient. `exclusive` refuse toute revendication RDPL, renvoie le joueur vers la commande de revendication de FTB et désactive la protection RDPL tant que des revendications FTB sont actives. Sans revendication FTB active, `yield` et `exclusive` se comportent comme `independent`, et une ligne est journalisée au démarrage du serveur.

### Règles de zone

*équipes*

`<namespace>/zones/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, une zone par fichier, et plusieurs fichiers se cumulent. Une zone est un espace fixe d'une dimension où les joueurs ne peuvent pas casser, poser, utiliser ni ouvrir certaines choses, ni voler. C'est une règle statique qui n'a pas besoin de revendication.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` et `leave` acceptent la forme objet, avec `runs` et les membres de script à côté, et la fonction s'exécute d'abord, puis le script. `when` accepte un membre `script` à côté de ses clés JSON : la zone s'applique tant que le script renvoie vrai. Un script `when` qui échoue compte comme faux : la zone ne s'applique pas, et le journal le nomme. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Un second fichier de zone, qui garde les outils et les dégâts hors d'une boîte pour tout le monde sauf les joueurs en mode créatif. Les joueurs en mode créatif peuvent toujours labourer à la houe et blesser les animaux là-bas :

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Clé               | Requis | Valeur         | Défaut             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------- | ------ | -------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | non    | texte          | le nom du fichier  | Le nom que le journal utilise pour la zone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `where`           | non    | objet          | le monde entier    | Où se trouve la zone. Un joueur est dans la zone quand chaque portée donnée correspond. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `except`          | non    | objet          | personne           | Les joueurs que la zone laisse tranquilles. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `break`           | non    | objet          | aucune règle       | Quels blocs un joueur peut casser. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `place`           | non    | objet          | aucune règle       | Quels blocs un joueur peut poser, et sur quoi il peut se tenir. Voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `use`             | non    | objet          | aucune règle       | Quels objets un joueur peut utiliser d'un clic droit                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `open`            | non    | objet          | aucune règle       | Quels conteneurs un joueur peut ouvrir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `denyToolActions` | non    | texte ou liste | aucun              | Actions d'outil refusées dans la zone : `hoe_till` (une houe qui transforme la terre ou l'herbe en terre labourée), `axe_strip` (une hache qui écorce une bûche) et `shovel_flatten` (une pelle qui transforme l'herbe en chemin). Les noms ne sont pas sensibles à la casse. Le bloc travaillé doit être dans la zone, et le joueur refusé voit le `message` de la zone. Une valeur qui n'est ni un texte ni une liste, une entrée qui n'est pas un texte, et un nom qui n'est aucun des trois sont chacun consignés et ignorés |
| `damage`          | non    | objet          | aucun              | Protège les êtres vivants contre les dégâts dans la zone. Voir plus bas                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `mobs`            | non    | objet          | aucun              | `{"deny": [identifiants ou types]}` : les êtres vivants de ces identifiants, ou de types comme `#monster`, sont retirés dès qu'ils apparaissent ou sont invoqués dans la zone, et les apparitions naturelles y sont refusées. Les mobs déjà présents dans le monde restent. Les joueurs et `except` n'ont pas d'importance                                                                                                                                                                                                       |
| `fly`             | non    | booléen        | `true`             | `false` : une fois par seconde, un joueur dans la zone qui vole est redescendu et perd la capacité de voler, sauf en mode créatif ou spectateur, auquel cas seul le vol s'arrête                                                                                                                                                                                                                                                                                                                                                 |
| `message`         | non    | texte          | `rdpl.zone.denied` | Une clé de langue affichée au-dessus de la barre d'accès rapide au joueur refusé, au plus toutes les deux secondes. Par défaut elle dit `Vous ne pouvez pas faire cela ici`                                                                                                                                                                                                                                                                                                                                                      |

| Clé de `where` | Valeur                      | Rôle                                                                                                                                                                  |
| -------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`    | nom de dimension            | Seulement cette dimension, nommée comme partout ailleurs dans RDPL, avec ou sans son namespace. Absent : toutes les dimensions                                        |
| `dimensions`   | liste de noms de dimensions | Seulement ces dimensions, nommées de la même façon. Si omis : toutes les dimensions. Avec `dimension` aussi, les deux doivent correspondre                            |
| `environments` | liste de noms               | Seulement là où l'un de ces environnements est actif au bloc, comme dans [Environnements](06-the-world.md#environnements). Si omis : tous                             |
| `seasons`      | liste de noms               | Seulement pendant que la dimension est dans l'une de ces saisons. Si omis : toutes                                                                                    |
| `biomes`       | liste de noms               | Seulement dans ces biomes, nommés comme partout ailleurs, avec `#name` pour un type de biome. Si omis : tous                                                          |
| `structures`   | liste de noms               | Seulement à moins de 32 blocs d'une de ces structures, nommées comme dans `structures` d'une carte. Si omis : toutes                                                  |
| `team`         | liste de noms d'équipes     | Seulement pour les joueurs de l'une de ces équipes de scoreboard. Une zone avec `team` ne s'applique pas aux dégâts sans joueur attaquant. Si omis : tous les joueurs |
| `box`          | six numéros de blocs        | `[x1, y1, z1, x2, y2, z2]`, deux coins opposés dans un ordre quelconque, tous deux inclus. Le bloc travaillé doit être à l'intérieur. Absent : aucune limite          |
| `claim`        | booléen                     | `true` : seulement dans les chunks revendiqués dans [Chunks revendiqués](#chunks-revendiqués). `false` ou absent : les revendications ne comptent pas                 |

| Clé de `except` | Valeur                  | Rôle                                                                                                                                                                                             |
| --------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `creative`      | booléen                 | `true` : les joueurs en mode créatif sont ignorés                                                                                                                                                |
| `tag`           | texte                   | Les joueurs portant ce tag de scores, posé avec `/tag`, sont ignorés                                                                                                                             |
| `team`          | liste de noms d'équipes | Les joueurs de l'une de ces équipes de scoreboard sont ignorés                                                                                                                                   |
| `standing`      | objet                   | Les joueurs qui y répondent sont ignorés. Il prend les mêmes clés que le standing d'une porte : `team`, `notTeam`, `anyTeam`, `tag`, `objective` avec `scoreAtLeast`, `scoreOf` et `dietAtLeast` |

`break`, `place`, `use` et `open` prennent chacun ces clés. Chacune est facultative, et une règle sans aucune d'elles est ignorée et le journal le signale.

| Clé     | Valeur                 | Rôle                                                                                                                                                                                           |
| ------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow` | liste d'ids ou de tags | Seuls ceux-ci sont permis, tout le reste est refusé                                                                                                                                            |
| `deny`  | liste, ou `"all"`      | Ceux-ci sont refusés. `"all"` refuse tout                                                                                                                                                      |
| `on`    | liste d'ids ou de tags | `place` seulement : un bloc ne peut être posé que si le bloc en dessous est l'un de ceux-ci. Cela s'ajoute à `allow` et `deny`, si bien qu'une pose que les autres clés refusent reste refusée |
| `close` | booléen                | `open` seulement : ferme aussi un conteneur déjà ouvert. Défaut `false`. Voir plus bas                                                                                                         |

Une entrée est un id de bloc ou d'objet comme `minecraft:chest`, un id finissant par `*` pour tout un namespace comme `minecraft:*`, ou `#nom` pour un tag. `break`, `place`, `open` et `on` correspondent à des blocs et lisent les tags de blocs, et `use` correspond à l'objet dans la main du joueur et lit les tags d'objets. Un id ou un tag qu'aucun registre ne connaît est journalisé et ne correspond à rien.

**`open`** s'applique seulement à un bloc qui ouvre un menu quand on l'utilise : un bloc avec un conteneur ou une machine (un coffre, un four, un entonnoir), une table d'artisanat ou une enclume, et un bloc entité qui en propose un. Tout autre bloc n'est jamais refusé par `open`, quoi que liste `allow`. Un clic refusé ne fait rien, si bien que le menu ne s'ouvre pas.

**`use`** refuse seulement l'objet. Un clic droit sur un bloc avec un objet refusé actionne quand même le bloc, comme appuyer sur un bouton. Le bloc sous le clic ne fait pas partie de la règle.

**`damage`** refuse les dégâts aux êtres vivants listés pendant qu'ils se tiennent dans la zone, quel que soit l'attaquant. Ce qui est testé par `where`, c'est le bloc de l'entité elle-même. Une entrée de `entities` est un id d'entité comme `minecraft:pig`, avec ou sans l'espace de noms `minecraft:`, un genre (`#monster`, `#creature`, `#ambient` ou `#water_creature`), ou un tag de type d'entité avec un espace de noms, comme `#c:bosses`. Les dégâts qui contournent l'invulnérabilité, comme le vide ou `/kill`, ne sont jamais refusés. Un joueur qui attaque et correspond à `except` n'est jamais refusé, si bien qu'une zone qui exclut les joueurs créatifs leur laisse leurs attaques. Un attaquant refusé qui est un joueur voit le `message` de la zone ; les autres attaquants sont arrêtés sans message. Un `damage` qui n'est pas un objet, un `entities` qui n'est pas une liste, une entrée `#` qui n'est ni un genre ni un tag d'entité, une entrée qui n'est pas un texte, ou une liste `entities` sans rien d'utilisable est consigné, et le `damage` est ignoré.

| Clé de `damage`        | Requis | Valeur                          | Défaut  | Rôle                                                                                                                            |
| ---------------------- | ------ | ------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `entities`             | oui    | liste d'ids, de genres, de tags | aucun   | Les êtres vivants que protège la zone                                                                                           |
| `unlessAttackerInside` | non    | booléen                         | `false` | `true` : les dégâts d'un attaquant qui est lui aussi dans la zone sont permis, et seuls ceux venant de l'extérieur sont refusés |
| `allowNoAttacker`      | non    | booléen                         | `false` | `true` : les dégâts sans attaquant, comme une chute, le feu ou la lave, sont permis. `false` : ils sont refusés aussi           |

Une valeur de `unlessAttackerInside` ou `allowNoAttacker` qui n'est pas `true` ou `false` est signalée et compte comme `false`.

**`close`** fait juger `open` plus que le bloc cliqué. Avec elle, un conteneur qu'un joueur a ouvert en cliquant sur un bloc à l'extérieur de la zone est refermé aussitôt, tant que le joueur se tient dans la zone, si la règle `open` refuse ce bloc. Le joueur voit le `message` de la zone. Sans elle, seul le bloc cliqué décide. `close` n'est lue que dans `open` et compte comme `false` sauf si elle vaut `true` ou `false`, ce qui est signalé sinon. Elle ne ferme que les conteneurs ouverts en cliquant sur un bloc, pas ceux ouverts autrement.

Un fichier de zone sans aucune de `break`, `place`, `use`, `open`, `damage`, `denyToolActions` ou `fly: false` est ignoré, et le journal le signale. Un `where.box` qui ne compte pas six nombres est signalé comme `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, et la zone n'est pas chargée.

**Qui est dans la zone.** `break`, `place` et `open` regardent le bloc cassé, posé ou cliqué, si bien qu'un joueur à l'extérieur ne peut pas travailler des blocs à l'intérieur de la zone, et qu'un joueur à l'intérieur peut travailler des blocs à l'extérieur. `use` sur un bloc fonctionne de la même façon, tandis que `use` dans les airs et `fly` regardent le bloc où se tient le joueur. Une zone sans `where` couvre tous les joueurs du monde. Les joueurs qui correspondent à `except` ne sont jamais refusés ni redescendus.

**Vol.** `fly: false` ne fait que couper le vol. Un joueur qui quitte la zone garde son vol coupé jusqu'à ce qu'autre chose le lui rende, comme le mode créatif ou une commande.

Sans fichier, rien n'est restreint. Le journal affiche `Loaded N zone(s)` quand les fichiers se chargent, et `/rdplserver reload` les recharge.

## Score

*modes de jeu*

`<namespace>/scoring/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent. Chaque fichier est un objectif.

Un objectif est un vrai objectif du tableau des scores du jeu lui-même : `/scoreboard players list` le lit et il garde ses scores à travers une sauvegarde. `criterion` est ce que le jeu compte de lui-même : `dummy` pour un score que seul ce pack fait bouger, ou `deathCount`, `playerKillCount`, `totalKillCount`, `health`, `air`, `armor`, `food`, `level`, `xp`, `trigger`, ou toute statistique écrite comme `/scoreboard` l'accepte, telle que `minecraft.custom:minecraft.jump`. Une statistique de la 1.12.2 comme `stat.jump` est lue comme celle qu'elle est devenue.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "display": "sidebar",
  "render": "integer",
  "teamTotals": true,
  "individuals": false,
  "carries": false,
  "awardsTo": "totals",
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": { "by": "leader", "lobby": "0,64,0", "says": "Waiting for {leader} to start the round", "leaderSays": "Type /rdpl round start", "lobbyJoins": true, "joinsSays": "Round is in progress, you can join after it ends" },
  "ends": {
    "afterMinutes": 10,
    "atScore": 100,
    "afterRounds": 3,
    "lastStanding": false,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "image": "mypack:textures/gui/results.png",
    "background": "1E2630",
    "seconds": 15
  }
}
```

### L'objectif

*score*

| Réglage       | Type    | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texte   | le nom du fichier | Le nom de l'objectif sur le tableau des scores, de 1 à 16 caractères                                                                                                                                                                                                                                                            |
| `displayName` | texte   | le nom            | Ce qui est montré aux joueurs à la place du nom                                                                                                                                                                                                                                                                                 |
| `criterion`   | texte   | `dummy`           | Ce que le jeu compte de lui-même. Un critère inconnu est refusé avec une ligne qui le dit                                                                                                                                                                                                                                       |
| `display`     | texte   | vide              | `sidebar`, `list`, `belowName` (`below_name` est accepté aussi) ou `sidebar.team.<color>`. Vide, il n'apparaît nulle part ; il n'y a pas d'écran de tableau des scores à ouvrir                                                                                                                                                 |
| `render`      | texte   | celui du critère  | `integer` ou `hearts`                                                                                                                                                                                                                                                                                                           |
| `teamTotals`  | booléen | `true`            | `true` : les points vont sur une ligne nommée d'après l'équipe du membre. `false` : aucun point ne va sur cette ligne                                                                                                                                                                                                           |
| `individuals` | booléen | `false`           | `true` : les points vont aussi sur une ligne propre au membre. `false` : ils n'y vont pas                                                                                                                                                                                                                                       |
| `carries`     | booléen | `false`           | `true` : l'objectif survit à une réinitialisation de la carte au lieu d'être effacé avec elle. Un décompte de victoires de manches en est un. `false` : il est effacé avec la carte                                                                                                                                             |
| `awardsTo`    | texte   | vide              | Un autre objectif auquel celui-ci donne un point à sa fin, au camp qui menait. Un classement par niveaux ne distribue rien                                                                                                                                                                                                      |
| `tiebreak`    | booléen | `false`           | `true` : une manche qui finit à égalité en tête tire au sort l'un des camps à égalité avec le hasard du monde, consigne le tirage et l'attribue comme d'habitude. Un match, un objectif sans `awardsTo`, tire au sort de la même façon et nomme le camp tiré en tête de ses résultats. `false` : l'égalité n'est pas départagée |

### Points

*score*

| Réglage               | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `points.kill`         | objet   | vide    | Id d'entité vers points, crédités au camp du tueur. `minecraft:player` donne des points pour un joueur tué ; `entity@rank`, comme `minecraft:zombie@brute`, ne marque que celle d'un mob de ce rang                                                                                                                                                                                         |
| clés de `points.kill` | texte   | aucun   | Outre `id` et `id@rank`, une clé peut être un type (`#monster`, `#creature`, `#ambient` ou `#water_creature`), qui rapporte des points pour tout mob de ce type, ou `*`, qui rapporte des points pour toute entité. Un meurtre prend la clé la plus précise qui convient : `id@rank`, puis `id`, puis le type, puis `*`. Si omis, seuls les identifiants et les rangs rapportent des points |
| `points.dimensions`   | liste   | toutes  | Identifiants des dimensions qui rapportent des points. Les points d'un meurtre, d'une mort, d'une réanimation, d'un raid ou d'un ordre de travail ne comptent que lorsque cela se produit dans l'une d'elles. Si omis ou vide, chaque dimension rapporte des points                                                                                                                         |
| `points.death`        | entier  | `0`     | Points à chaque mort d'un membre, quelle qu'en soit la cause. Peut être négatif                                                                                                                                                                                                                                                                                                             |
| `points.revive`       | entier  | `0`     | Points pour le membre qui réanime un coéquipier à terre, crédités à celui qui réanime. Peuvent être négatifs                                                                                                                                                                                                                                                                                |
| `points.raid`         | booléen | `false` | `true` : reprend les `points` de chaque [raid](#raids) gagné : chaque joueur à portée en reçoit autant, sur la ligne de son camp et, avec `individuals`, sur la sienne. `false` : les raids ne rapportent aucun point                                                                                                                                                                       |
| `points.order`        | booléen | `false` | `true` : reprend les `points` de chaque [ordre de travail](05-creatures-and-hazards.md#ordres-de-travail) rempli : chaque joueur récompensé reçoit ce nombre sur la ligne de son camp et, avec `individuals`, sur la sienne. `false` : les ordres de travail ne rapportent aucun point                                                                                                      |
| `points.ownKill`      | entier  | `0`     | Points pour la mort d'un membre du camp du tueur, à la place de la valeur de `kill`. 0 ne marque rien ; un nombre négatif est une pénalité                                                                                                                                                                                                                                                  |

`points` est ce que ce mod ajoute à ce que le jeu compte, injecté dans le même objectif pour que `/scoreboard` le lise toujours. `kill` vaut tant de points par id d'entité tuée, crédités au camp du tueur ; `death` vaut tant de points chaque fois qu'un membre d'un camp meurt, et peut être négatif. Avec `teamTotals`, les points vont sur une ligne portant le nom de l'équipe, ce qui permet à la barre latérale d'afficher quatre camps plutôt qu'une ligne par mob. `individuals` ajoute en plus une ligne par membre ; il est `false` par défaut, car une ligne par UUID de mob n'est que du bruit.

### Comment une manche se termine

*score*

| Réglage             | Type    | Défaut                             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------- | ------- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | entier  | `0`                                | La partie se termine dès qu'un camp atteint ce score. 0 ne termine jamais sur le score                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ends.afterMinutes` | entier  | `0`                                | La partie se termine après ce nombre de minutes. 0 ne termine jamais sur la durée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ends.afterRounds`  | entier  | `0`                                | Pour un objectif qu'un autre `awardsTo` : la partie se termine quand ce nombre de manches a été attribué au total, quels qu'en soient les vainqueurs. 0 ne termine jamais sur le nombre de manches                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ends.lastStanding` | booléen | `false`                            | `true` : la manche se termine quand il ne reste qu'un seul camp debout. Les camps en lice sont ceux qui comptent un joueur ou un mob vivant à l'ouverture de la manche, deux au minimum ; un joueur qui meurt est éliminé et passe en spectateur jusqu'à la fin de la manche, et un camp dont tous les joueurs sont éliminés ou partis et dont tous les mobs sont morts est tombé. Le camp resté debout remporte la manche, et `awardsTo` l'enregistre pour ce camp quel que soit le score. Avec `resets` et `opens.by: leader`, la partie retourne ensuite au hall d'attente. Le `standIn` d'un camp n'est pas invoqué de nouveau pendant une telle manche. `false` : aucune manche ne se termine quand un seul camp reste debout |
| `ends.outSays`      | texte   | `You are out until the round ends` | Ce que l'on dit à un joueur éliminé. Vide : ne dit rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ends.watchesBoard` | booléen | `false`                            | `true` : l'objectif du tableau des scores est surveillé, et la manche se termine dès qu'il atteint `atScore`, quelle que soit la façon dont il y est arrivé. Nécessite `atScore` supérieur à 0                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `ends.locksTeams`   | booléen | `true`                             | `true` : rejoindre un camp pendant une manche en cours attend la fin de celle-ci, pour que personne ne s'invite dans une manche déjà comptabilisée. `false` : on rejoint aussitôt, même en plein milieu d'une manche                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

`ends` termine la partie, soit dès qu'un camp atteint `atScore`, soit une fois `afterMinutes` écoulées. Le classement est alors affiché, établi par le jeu lui-même : dans le chat, ou sous forme de carte si `results` en demande une. Un joueur sans ce mod reçoit le même classement en lignes de chat, afin que personne ne reste sans résultat. Avec `resets`, cette fin est celle d'une manche : le classement reste affiché pendant `intermissionSeconds` tandis qu'un compte à rebours défile dans la barre d'action, la carte est réinitialisée jusqu'à l'accueil, puis la manche suivante s'ouvre après un décompte de cinq secondes. `awardsTo` attribue la manche au camp qui menait, sur un objectif que `carries` reporte d'une réinitialisation à l'autre. Un objectif reporté peut se terminer de lui-même -- `atScore` pour un meilleur des N, `afterRounds` pour un nombre fixe de manches -- et son classement est effacé à la réinitialisation suivante, de sorte qu'une nouvelle partie s'ouvre.

### Barre de boss de la manche

*score*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Réglage              | Type  | Défaut                         | Rôle                                                                                                                                                                                                                                                                        |
| -------------------- | ----- | ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | objet | aucun                          | Affiche une barre de boss à tous les joueurs tant que la manche se déroule                                                                                                                                                                                                  |
| `bossBar.name`       | texte | le `displayName` de l'objectif | Le titre de la barre                                                                                                                                                                                                                                                        |
| `bossBar.color`      | texte | `purple`                       | `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                                               |
| `bossBar.style`      | texte | `progress`                     | `progress`, `notched_6`, `notched_10`, `notched_12` ou `notched_20`                                                                                                                                                                                                         |
| `bossBar.background` | objet | aucun                          | Une texture dessinée derrière la barre et son titre : `texture` (`namespace:chemin.png`, obligatoire), `width` et `height` (182 et la hauteur de la ligne de la barre par défaut), `x` et `y` (décalage depuis le coin supérieur gauche de la ligne du titre, 0 par défaut) |

La barre apparaît à l'ouverture de la manche et disparaît à sa fin. Avec `ends.afterMinutes`, elle se vide à mesure que le temps s'écoule. Sinon, avec `ends.atScore`, elle se remplit à mesure que le camp en tête approche de ce score. Sans l'un ni l'autre, elle reste pleine. Une valeur inconnue de `color` ou `style` est consignée dans le journal et la valeur par défaut est utilisée.

### Entre les manches

*score*

| Réglage                    | Type    | Défaut                        | Rôle                                                                                                                                                                                                                                                        |
| -------------------------- | ------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.resets`              | booléen | `false`                       | `true` : la fin de la manche réinitialise la carte, comme le décrivent `resetSays` et les autres réglages de réinitialisation sous [Modèles de monde](06-the-world.md#modèles-de-monde), puis une nouvelle manche s'ouvre. `false` : la carte est conservée |
| `ends.intermissionSeconds` | entier  | `10`                          | Durée pendant laquelle le classement reste affiché entre la fin et la réinitialisation                                                                                                                                                                      |
| `ends.intermissionSays`    | texte   | `Round cooldown {seconds}`    | Affiché dans la barre d'action chaque seconde de l'intermède après la fin d'une manche, `{seconds}` décomptant jusqu'à la réinitialisation. Vide : n'affiche rien                                                                                           |
| `ends.startsSays`          | texte   | `Round starting in {seconds}` | Affiché dans la barre d'action pendant le décompte de cinq secondes qui ouvre la manche suivante après la réinitialisation, `{seconds}` décomptant. Vide : n'affiche rien                                                                                   |

### Le hall d'attente

*score*

| Réglage            | Type    | Défaut                                             | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens`            | objet   | vide                                               | Regroupe les réglages de hall ci-dessous, chacun écrit à l'intérieur. S'il manque, chacun garde sa valeur par défaut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `opens.by`         | texte   | `auto`                                             | `auto` ouvre la manche suivante d'elle-même, cinq secondes après la réinitialisation. `leader` garde plutôt la partie dans un hall d'attente : après la réinitialisation, et au premier chargement du monde, rien n'est comptabilisé et aucune horloge ne tourne, les camps peuvent être rejoints et quittés librement, et la manche ne s'ouvre que lorsque le chef d'un camp, ou un opérateur, exécute `/rdplserver round start`, et pas tant que quelqu'un lit encore l'introduction du monde ; ensuite le décompte de cinq secondes s'écoule, les tirages sont faits, et chaque camp est placé à son `spawn`. Tant que le monde attend, jusqu'à la fin du décompte de cinq secondes, les joueurs restent où ils se trouvent et ne peuvent rien casser, poser, utiliser, frapper ni lâcher, ne subissent aucun dégât, et la ligne d'attente leur est montrée quand ils essaient ; tout le reste du vivant reste immobile : ni IA, ni déplacement. Les commandes fonctionnent toujours, on peut donc rejoindre des camps et lancer la manche |
| `opens.says`       | texte   | `Waiting for {leader} to start the round`          | Affiché au milieu de l'écran, comme l'accueil, à chaque joueur qui n'est pas chef : à son arrivée dans le hall d'attente après l'introduction, une fois l'accueil montré ; à la réouverture du hall après une manche ; à chaque changement, quand un chef arrive ou part ; et quand il tente quelque chose que le hall refuse. `{leader}` désigne les chefs de tous les camps, ou `a leader` tant que personne ne dirige. Vide : n'affiche rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `opens.leaderSays` | texte   | `Type /rdpl round start`                           | Affiché de la même manière et aux mêmes moments au joueur qui dirige un camp, à la place de `opens.says`. Vide : n'affiche rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `opens.lobby`      | texte   | aucun                                              | `x,y,z` dans l'Overworld, ou `dimension:x,y,z` dans un autre monde, comme `minecraft:the_nether:0,64,0`, là où tout le monde attend tant que le hall tient : chaque joueur, et chaque mob vivant d'un camp, est placé sur un anneau autour de ce point, tous tournés vers son centre, si bien qu'ils se regardent fixement. Chacun reçoit un arc aussi large que lui plus deux blocs, pour qu'aucun n'en chevauche un autre, et l'anneau s'agrandit à mesure que d'autres arrivent ; il est redessiné chaque fois que quelqu'un le rejoint ou le quitte. La hauteur est celle du sol sur lequel ils se tiennent, cherché à trois blocs près dans les deux sens. Joueurs et mobs passent directement dans ce monde et en reviennent, sans qu'aucun portail soit construit. À l'ouverture de la manche, les joueurs vont au `spawn` de leur camp, et un mob encore debout est remis là où il était, dans son propre monde                                                                                                                       |
| `opens.lobbyJoins` | booléen | `false`                                            | `true` : place un joueur qui se connecte en cours de manche dans le hall d'attente en spectateur jusqu'à la fin de la manche, au lieu de l'endroit où il s'était déconnecté. Nécessite `opens.lobby`. `false` : un joueur qui se connecte en cours de manche revient à l'endroit où il s'était déconnecté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `opens.joinsSays`  | texte   | `Round is in progress, you can join after it ends` | Ce qu'on leur dit. Vide : ne dit rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Réinitialiser une manche

*score*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Réglage                 | Type   | Défaut                                                                                    | Rôle                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------- | ------ | ----------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | texte  | `none`                                                                                    | Ce que fait `/rdplserver round reset` pour le chef d'un camp pendant une manche. `now` termine la manche aussitôt et réinitialise la carte ; `vote` lance un vote à la place ; `none` ne donne au chef aucun pouvoir propre, il lance donc un vote comme n'importe quel autre joueur là où `players` le permet. Un opérateur réinitialise toujours aussitôt |
| `reset.players`         | texte  | `none`                                                                                    | `vote` permet à un joueur de n'importe quel camp de lancer un vote avec `/rdplserver round reset`. `none` laisse la réinitialisation au chef                                                                                                                                                                                                                |
| `reset.teams`           | liste  | vide                                                                                      | Les camps dont les joueurs peuvent lancer un vote. Vide : tous les camps                                                                                                                                                                                                                                                                                    |
| `reset.passPercent`     | entier | `51`                                                                                      | La part des votants, de 1 à 100, qui doit voter oui pour que la manche soit réinitialisée. `51` est plus de la moitié, `100` est tout le monde                                                                                                                                                                                                              |
| `reset.voteSeconds`     | entier | `30`                                                                                      | Durée d'un vote, cinq secondes au minimum. Il se clôt plus tôt dès que son issue est certaine                                                                                                                                                                                                                                                               |
| `reset.cooldownSeconds` | entier | `60`                                                                                      | Délai après un vote échoué avant qu'un autre puisse être lancé. Un chef avec `now` n'est pas freiné par ce délai                                                                                                                                                                                                                                            |
| `reset.leadSays`        | texte  | `{player} reset the round`                                                                | Dit à tout le monde quand la manche est réinitialisée aussitôt, `{player}` étant celui qui l'a réinitialisée. Vide : ne dit rien                                                                                                                                                                                                                            |
| `reset.voteSays`        | texte  | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Dit à tout le monde quand un vote est lancé, `{player}` étant celui qui l'a lancé. Vide : ne dit rien                                                                                                                                                                                                                                                       |
| `reset.tallySays`       | texte  | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Affiché dans la barre d'action chaque seconde d'un vote, `{seconds}` décomptant. Vide : n'affiche rien                                                                                                                                                                                                                                                      |
| `reset.passSays`        | texte  | `The vote passed, so the round is reset`                                                  | Dit à tout le monde quand un vote est adopté. Vide : ne dit rien                                                                                                                                                                                                                                                                                            |
| `reset.failSays`        | texte  | `The vote failed, so the round goes on`                                                   | Dit à tout le monde quand un vote échoue. Vide : ne dit rien                                                                                                                                                                                                                                                                                                |

Une réinitialisation interrompt la manche là où elle en est. Le classement est affiché sous `The round was reset`, personne ne remporte la manche, l'intermède décompte, et la carte est réinitialisée comme si la manche s'était terminée avec `ends.resets`, retour au hall d'attente là où `opens.by` vaut `leader`. Cela fonctionne que la manche doive ou non finir d'elle-même, mais pas dans le hall d'attente, ni pendant le décompte qui ouvre une manche, ni une fois la manche terminée et sa réinitialisation en route ; un vote encore en cours à ce moment-là est abandonné.

Chaque joueur en ligne appartenant à un camp vote, quel que soit son camp, avec `/rdplserver round vote yes` ou `no`, et peut changer son vote tant qu'il dure. Celui qui lance le vote a voté oui, et un joueur qui n'a pas voté à l'expiration du temps compte comme non. Dans un pack avec des camps, un joueur sans camp ne lance ni ne vote ; dans un pack sans camps, tous les joueurs en ligne le font. Le premier fichier de score dont le `reset` permet à quelqu'un de réinitialiser est celui qui est utilisé.

### Résultats

*score*

| Réglage              | Type    | Défaut              | Rôle                                                                                                         |
| -------------------- | ------- | ------------------- | ------------------------------------------------------------------------------------------------------------ |
| `results.card`       | booléen | `false`             | `true` : affiche le classement sous forme de carte plutôt que dans le chat. `false` : l'affiche dans le chat |
| `results.title`      | texte   | le nom et `results` | Le titre de la carte                                                                                         |
| `results.icon`       | texte   | vide                | Un objet dessiné sur la carte, p. ex. `minecraft:tnt`                                                        |
| `results.image`      | texte   | vide                | Une image dessinée sur la carte à la place d'un objet                                                        |
| `results.background` | texte   | une ardoise sombre  | La couleur de fond de la carte                                                                               |
| `results.seconds`    | entier  | `8`                 | Durée d'affichage de la carte, une seconde au minimum                                                        |

### Tours

*score*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTags": ["duelist"],
    "mobTypes": ["minecraft:zombie"]
  }
}
```

| Réglage             | Type       | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                            |
| ------------------- | ---------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | texte      | `fixed`  | Qui joue quand, fixé au début de chaque cycle. `fixed` garde l'ordre dans lequel les camps ont été vus pour la première fois, `random` mélange à chaque cycle, `lowestFirst` commence par le score le plus bas sur cet objectif et `lastWinner` commence par le camp qui a gagné la dernière manche, le reste dans l'ordre fixe |
| `turns.seconds`     | entier     | `60`     | Combien de temps dure un tour, au moins une seconde                                                                                                                                                                                                                                                                             |
| `turns.gapSeconds`  | entier     | `3`      | Une pause entre les tours, pendant laquelle tous les camps attendent. 0 enchaîne directement                                                                                                                                                                                                                                    |
| `turns.held`        | texte      | `frozen` | Comment un joueur attend son tour : `frozen` le fige et l'empêche de frapper, creuser, construire, utiliser ou jeter, comme le fait le hall d'attente ; `spectator` ou `adventure` le met dans ce mode de jeu jusqu'à son tour puis lui rend le sien                                                                            |
| `turns.endsAtScore` | entier     | `0`      | Les tours s'arrêtent, et la manche avec eux, dès qu'un camp atteint ce score sur l'objectif. 0 ne finit jamais au score                                                                                                                                                                                                         |
| `turns.cycles`      | entier     | `0`      | Les tours s'arrêtent, et la manche avec eux, après ce nombre de cycles, un cycle étant un tour pour chaque camp en jeu. 0 continue jusqu'à ce que quelque chose d'autre finisse la manche                                                                                                                                       |
| `turns.mobTags`     | liste      | vide     | Des tags de scoreboard qui font entrer dans les tours un mob sans équipe, un groupe par tag                                                                                                                                                                                                                                     |
| `turns.mobTypes`    | liste      | vide     | Des identifiants d'entité qui font entrer dans les tours un mob sans équipe, un groupe par identifiant                                                                                                                                                                                                                          |
| `skipDead`          | true/false | `false`  | `true` : un joueur mort est sauté quand le tour revient                                                                                                                                                                                                                                                                         |

`turns` fait jouer les camps à tour de rôle pendant une manche. Chaque équipe est un camp ; sans équipes, chaque joueur est un camp à lui seul, et un mob d'une équipe joue avec elle. Pendant qu'un camp a son tour, tous les autres attendent : leurs joueurs comme le dit `held`, leurs mobs figés comme le hall d'attente les retient. Un camp sans personne en jeu, ou dont tous les joueurs sont éliminés, est sauté.

Chaque tour est annoncé dans le chat, et son chrono défile sur la barre d'action. Le camp dont c'est le tour est prévenu dans le chat avec un son à 10 secondes de la fin, puis à 3. `/rdplserver game pass`, ou un clic droit avec un objet qui a `passesTurn`, termine un tour plus tôt : un joueur ne passe que le tour de son propre camp, et un bloc de commande ou la console passe celui de qui joue.

Finir sur `endsAtScore` ou `cycles` termine la manche comme toute autre fin : le classement s'affiche, `awardsTo` et `tiebreak` s'appliquent, et `ends.resets` réinitialise la carte. Seul le premier fichier de score avec `turns` fait jouer à tour de rôle. Les textes sont les clés `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` et `noturns`, que le `says` d'un fichier de dés peut changer.

## Raids

*modes de jeu*

`<namespace>/raids/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier est un raid.

Un raid est le type que le jeu connaît depuis la 1.14, mené sur l'un des villages du jeu. Il commence quand un joueur sous l'effet `omen` se trouve dans un village : l'effet est retiré, et une barre de boss apparaît pour chaque joueur à moins de `reach` du centre du village. Après `waveDelay` ticks, la première vague arrive sur un anneau autour du village et marche vers le centre, attaquant en chemin joueurs, villageois et golems de fer. Les pillards ne se blessent ni ne se ciblent jamais entre eux : une flèche perdue ou un coup entre deux d'entre eux ne fait rien. La barre montre la santé qu'il reste à la vague, et compte les pillards une fois qu'il n'en reste que deux ou moins. Quand une vague a disparu, la suivante attend `waveDelay` ticks. Quand la dernière vague a disparu et que rien n'est revenu pendant deux secondes, le raid est gagné ; quand tous les villageois sont morts ou que le village lui-même a disparu après l'arrivée d'une vague, il est perdu. Dans les deux cas la barre l'annonce pendant trente secondes, et la fonction correspondante s'exécute en tant que chaque joueur à portée.

Un raid en cours est sauvegardé avec le monde, et ses pillards reprennent leur marche après un rechargement. Il s'arrête sans conclusion en mode paisible, après `timeout` ticks, ou quand aucun emplacement autour du village ne peut accueillir une vague. Un village est l'endroit où le jeu garde ses points de village, les lits, postes de travail et cloches que les villageois revendiquent : son centre est le milieu de ces points, il s'étend sur au moins 32 blocs autour, et ses villageois sont ceux situés dans cette portée et à quatre blocs de la hauteur du centre. Le `minecraft:bad_omen` du jeu déclenche d'abord le raid du jeu, c'est pourquoi un raid nomme un effet propre à son pack. Un [environnement](06-the-world.md#environnements) peut aussi lancer des raids sur une horloge et changer leurs vagues et leurs points.

Tant qu'une vague est sur le village, ses villageois courent chez eux et y restent, comme lorsque la cloche du jeu sonne. Les pillards détruisent les portes en bois sur leur chemin pour les atteindre, douze secondes par porte, en difficulté normale et difficile tant que `mobGriefing` vaut `true` ; les portes en fer résistent. Un bloc de type `bell` est une cloche de village où qu'il se trouve, et sonne comme le décrit [Cloches](03-blocks-and-items-1.md#cloches) ; le `bell` du raid désigne tout autre bloc à faire sonner comme tel. Chaque cloche du village sonne à l'arrivée d'une vague, et un bloc désigné sonne aussi quand un joueur l'utilise : les villageois à moins de 48 blocs se cachent pendant quinze secondes et les pillards à moins de 48 blocs luisent pendant trois. `minecraft:bell` se trouve déjà dans les villages du jeu et peut être désignée, et elle continue de sonner à la manière du jeu aussi ; le bloc de cloche propre à un pack est placé dans le village par une structure NBT, comme parcelle ou comme pièce centrale de la place.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "reach": 96,
  "timeout": 48000,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "bell": "minecraft:bell",
  "waves": [
    [ { "entity": "minecraft:vindicator", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evoker" }, { "entity": "minecraft:vindicator", "count": 4 } ]
  ]
}
```

### Le raid

*raids*

`starts`, `onWave`, `wins` et `loses` acceptent la forme objet : `runs` nomme la fonction, et `scriptFile` ou `script`, `args` et `include` se trouvent à côté. La fonction s'exécute d'abord, puis le script. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Réglage         | Type                 | Défaut        | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------- | -------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `omen`          | nom d'effet          | aucun, requis | L'effet qui déclenche le raid quand son porteur se trouve dans un village. N'importe quel effet enregistré convient, y compris une potion propre au pack                                                                                                                                                                                                                                                                                                |
| `name`          | texte                | `Raid`        | Le titre de la barre de boss                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `color`         | texte                | `red`         | La couleur de la barre : `pink`, `blue`, `red`, `green`, `yellow`, `purple` ou `white`                                                                                                                                                                                                                                                                                                                                                                  |
| `bossBar`       | objet                | aucun         | La barre de boss : `name`, `color`, `style` et `background`, comme le `bossBar` d'une créature. Un `name` ou un `color` omis revient au `name` et au `color` ci-dessus, et un `style` omis vaut `notched_10`                                                                                                                                                                                                                                            |
| `waves`         | liste de vagues      | aucun, requis | Chaque vague est une liste de groupes, et les vagues arrivent dans l'ordre                                                                                                                                                                                                                                                                                                                                                                              |
| `anywhere`      | booléen              | `false`       | À `true`, le présage lance aussi ce raid sur un joueur éloigné de tout village, centré sur lui. Un tel raid, comme celui lancé par `/rdplserver raid`, n'a pas besoin de village : il ne peut pas être perdu, ne se termine que par une victoire ou après `timeout`, et fait sonner chaque cloche à moins de 32 blocs du centre. Les points et le butin sont versés comme pour tout autre raid. `false` : le présage ne lance des raids qu'aux villages |
| `waveDelay`     | entier               | `300`         | Ticks avant la première vague, et entre la fin d'une vague et la suivante                                                                                                                                                                                                                                                                                                                                                                               |
| `spawnDistance` | entier               | `32`          | À quelle distance du centre du village arrive une vague. Les premiers essais se font au double de cette distance, puis à cette distance, puis à l'intérieur du village                                                                                                                                                                                                                                                                                  |
| `reach`         | entier               | `96`          | Les joueurs à moins de ce nombre de blocs du centre voient la barre, et la fonction de fin s'exécute en tant qu'eux. Un pillard qui s'écarte de seize blocs au-delà quitte le raid                                                                                                                                                                                                                                                                      |
| `timeout`       | entier               | `48000`       | Ticks après lesquels un raid inachevé s'arrête sans conclusion. `0` ne l'arrête jamais                                                                                                                                                                                                                                                                                                                                                                  |
| `sound`         | nom de son           | aucun         | Joué à chaque joueur à portée, depuis le côté d'où vient la vague, à l'arrivée de chaque vague                                                                                                                                                                                                                                                                                                                                                          |
| `wins`          | fonction             | aucun         | S'exécute en tant que chaque joueur à portée quand le raid est gagné                                                                                                                                                                                                                                                                                                                                                                                    |
| `loses`         | fonction             | aucun         | S'exécute en tant que chaque joueur à portée quand le raid est perdu                                                                                                                                                                                                                                                                                                                                                                                    |
| `points`        | entier               | `0`           | Points crédités à chaque joueur à portée quand le raid est gagné, dans chaque objectif dont `points.raid` vaut `true`. Une défaite ne rapporte rien                                                                                                                                                                                                                                                                                                     |
| `loot`          | table de butin       | aucun         | Une table de butin tirée une fois pour chaque joueur à portée quand le raid est gagné. Les objets vont dans son inventaire, ou tombent à ses pieds s'il est plein                                                                                                                                                                                                                                                                                       |
| `bell`          | nom de bloc ou liste | aucun         | Autres blocs qui sonnent comme une cloche, quand un joueur les utilise et à chaque arrivée de vague. Un bloc de type `bell` sonne sans être nommé                                                                                                                                                                                                                                                                                                       |
| `onWave`        | fonction             | aucun         | Exécutée en tant que chaque joueur à portée à chaque arrivée d'une vague                                                                                                                                                                                                                                                                                                                                                                                |
| `waveLoot`      | table de butin       | aucun         | Une table de butin tirée une fois pour chaque joueur à portée à chaque arrivée d'une vague. Les objets vont dans son inventaire, ou tombent à ses pieds quand il est plein                                                                                                                                                                                                                                                                              |

### Un groupe

*raids*

| Réglage  | Type                         | Défaut        | Rôle                                                                                       |
| -------- | ---------------------------- | ------------- | ------------------------------------------------------------------------------------------ |
| `entity` | nom d'entité                 | aucun, requis | Ce qui arrive. Une variante d'entité garde tout son comportement propre et gagne la marche |
| `count`  | entier ou `{ "min", "max" }` | `1`           | Combien arrivent                                                                           |

---

### Raids sur les bases et les joueurs

*raids*

Un raid peut viser une base qu'un joueur a construite, ou le joueur lui-même, et pas seulement un village. La liste `target` nomme les types par ordre de priorité ; le premier type qui trouve une cible lance le raid, et `anywhere` reste tenté en dernier. Un fichier de raid qui ne liste ni `base` ni `player` ignore l'objet `base` et se comporte comme avant.

Une base se repère à ce que le joueur a fait, pas seulement aux revendications. Le jeu tient par monde un relevé des lits et points d'apparition posés, des coffres et autres conteneurs à neuf emplacements ou plus ouverts, des blocs posés par les joueurs et du temps passé, par colonne de chunks. Les colonnes de chunks voisines qui marquent ensemble forment un groupe, et le groupe qui contient le lit du propriétaire ou le plus de temps est sa base. Son score est la somme des poids ci-dessous, sur tout le groupe, de sorte qu'un simple lit de la première nuit (20) reste sous le `minScore` par défaut de 40. Les blocs posés ne comptent que dans un chunk où le joueur a dormi, ouvert un coffre ou passé une minute. Quand une revendication couvre la base, qu'elle vienne des revendications RDPL ou des revendications FTB, la base compte comme revendiquée : une revendication RDPL nomme aussi le propriétaire et ajoute des points `claim` pour chaque chunk revendiqué, jusqu'à 100 chunks, tandis qu'une revendication FTB marque seulement la base comme revendiquée et le joueur qui l'a bâtie reste propriétaire. Une base avec des revendications RDPL est trouvée même quand rien d'autre n'a été relevé. Seule la base d'un propriétaire, ou celle d'un membre de son équipe ou de sa revendication, peut être attaquée, sauf si `share` vaut `true`.

Un raid de base utilise le centre et le rayon de la base au lieu du village : les pillards arrivent sur des anneaux au rayon de la base plus deux fois `spawnDistance` et plus `spawnDistance`, les cloches dans l'anneau du rayon, et `reach` décide toujours qui voit la barre. Un raid `player` se centre sur le joueur au départ et, avec `follow`, le suit. Un second raid ne démarre jamais sur un propriétaire dont le raid est en cours, ni à moins du rayon de la base plus 32 blocs d'un autre raid.

Le raid se gagne comme tout raid, quand la dernière vague est éliminée. Il se perd quand aucun défenseur n'est à portée de `reach` pendant `loseGrace` ticks après l'arrivée de la première vague. Les défenseurs sont le propriétaire, s'il est en ligne, et les membres en ligne de l'équipe ou de la revendication du propriétaire, dans la dimension de la base, ainsi que la cible d'un raid `player`. Les villageois ne comptent pas. Un raid perdu exécute `loses` et affiche la carte de raid perdu à chaque défenseur en ligne dans cette dimension, même si aucun n'est à portée de `reach`. Seul un raid gagné verse `points` et `loot` et exécute `wins`, et il verse aux défenseurs à portée de `reach`, ou à chaque joueur à portée de `reach` avec `rewardAll`. Quand le propriétaire quitte, `onLogoff` décide : le raid se maintient, avec ses pillards à l'arrêt, puis s'arrête sans conclusion après `logoffGrace` ticks, ou continue, ou s'arrête aussitôt. Un défenseur qui revient pendant le délai reprend le raid. Quitter la dimension compte comme être absent.

Les pillards s'en prennent d'abord aux défenseurs, et avec `hostileToAll` à tout autre joueur qu'ils voient. Ils brisent les portes en bois non revendiquées comme dans un raid de village, douze secondes chacune, tant que `mobGriefing` vaut `true` ; les portes en fer tiennent. Une porte en terrain revendiqué reste protégée, sauf si `breakClaimed` vaut `allow` et que la revendication appartient au propriétaire du raid ; les revendications FTB restent protégées dans tous les cas. Les autres blocs, trappes comprises, ne se brisent que s'ils sont listés dans `breakable`, et une trappe ouverte se traverse.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindicator", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

Les formes de commande sont `/rdplserver raid <raid>` et `/rdplserver raid <raid> <player>`, qui suivent la liste `target` du raid pour ce joueur, `/rdplserver raid <raid> base [player]` et `/rdplserver raid <raid> player <player>`, qui forcent le type, et `/rdplserver raid <raid> <x> <y> <z>`, un raid autour de ce point. Les messages sont `rdpl.command.raidstarted` (commence au centre), `raidnotarget` (la liste `target` n'a rien trouvé pour le joueur), `raidnobase` (aucune base attaquable ni aucun joueur pour le type forcé), `raidownerbusy` (un raid est déjà en cours sur la base de ce propriétaire) et `raidbusy` (un autre raid est en cours près du point).

### Clés de cible du raid

*raids*

| Réglage  | Type           | Défaut                        | Rôle                                                                                                                                             |
| -------- | -------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `target` | liste de texte | `["village"]`                 | Les types à essayer dans l'ordre : `village`, `base` ou `player`. Un nom qui n'est aucun de ceux-là est écarté, et une liste vide vaut `village` |
| `base`   | objet          | toutes les valeurs par défaut | Les règles des raids `base` et `player`, ci-dessous. Lu seulement quand `target` en nomme un                                                     |

### Clés de la base

*raids*

| Réglage           | Type                   | Défaut      | Rôle                                                                                                                                                                                        |
| ----------------- | ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | texte                  | `any`       | Quelles bases peuvent être attaquées : `any`, `unclaimed` ou `claimed`                                                                                                                      |
| `minScore`        | nombre, 0 ou plus      | `40`        | Une base qui score moins n'est pas attaquable, et une cible `base` ne donne rien                                                                                                            |
| `fullScore`       | nombre, 0 ou plus      | `0`         | Le score à partir duquel toute la liste de vagues est utilisée. Un score plus bas réduit proportionnellement le nombre de pillards, à un au minimum. `0` désactive la mise à l'échelle      |
| `radius`          | entier, 16 à 128       | `48`        | La portée de la base en blocs. Un grand groupe peut l'agrandir                                                                                                                              |
| `weights`         | objet                  | ci-dessous  | Les points que chaque signal apporte au score                                                                                                                                               |
| `weights.bed`     | nombre, 0 ou plus      | `20`        | Un lit dans le groupe                                                                                                                                                                       |
| `weights.spawn`   | nombre, 0 ou plus      | `10`        | Un point d'apparition dans le groupe. Un lit posé comme point d'apparition donne les deux                                                                                                   |
| `weights.chest`   | nombre, 0 ou plus      | `3`         | Chaque conteneur ouvert à neuf emplacements ou plus, jusqu'à 8 par colonne de chunks                                                                                                        |
| `weights.placed`  | nombre, 0 ou plus      | `0.05`      | Chaque bloc posé par un joueur, jusqu'à 4000 par colonne de chunks                                                                                                                          |
| `weights.minutes` | nombre, 0 ou plus      | `0.5`       | Chaque minute passée là par un joueur, jusqu'à 60 par colonne de chunks. Les joueurs en mode créatif ou spectateur ne comptent pas, voir `creative`                                         |
| `weights.claim`   | nombre, 0 ou plus      | `10`        | Chaque chunk que le propriétaire a revendiqué avec des revendications RDPL, jusqu'à 100. Un poids de `0` désactive ce signal                                                                |
| `decayDays`       | nombre, 0 ou plus      | `0`         | Jours sur lesquels ce qu'une colonne de chunks a relevé s'estompe jusqu'à zéro. `0` ne s'estompe jamais                                                                                     |
| `cellFloor`       | nombre                 | `1`         | Une colonne de chunks qui score ce chiffre ou moins ne rejoint jamais un groupe                                                                                                             |
| `cellCap`         | entier, 100 ou plus    | `20000`     | Le nombre de colonnes de chunks conservées. À la limite, les plus anciennes et les moins bien notées sont retirées                                                                          |
| `creative`        | booléen                | `false`     | `true` : le temps passé par les joueurs en mode créatif compte. `false` : il ne compte pas                                                                                                  |
| `chance`          | nombre, 0 à 1          | `1`         | La chance qu'une horloge d'[environnement](06-the-world.md#environnements) lance le raid quand il est dû. Un présage ou une commande le lance toujours                                      |
| `rollEvery`       | entier, 20 ou plus     | `6000`      | Ticks avant qu'un joueur dont le tirage a échoué soit tiré à nouveau                                                                                                                        |
| `cooldown`        | entier, 0 ou plus      | `0`         | Ticks après la fin d'un raid sur un propriétaire avant qu'un autre puisse démarrer sur lui. `0` signifie aucun                                                                              |
| `onlineOnly`      | booléen                | `true`      | `true` : un raid ne démarre que pendant que le propriétaire ou un membre est en ligne. `false` : un raid peut démarrer alors que personne de la base n'est en ligne                         |
| `share`           | booléen                | `false`     | Quand `false`, un joueur ne peut attaquer qu'une base qu'il possède ou dont il est membre. Quand `true`, la base trouvée près de lui est attaquée, quel qu'en soit le propriétaire          |
| `loss`            | texte                  | `defenders` | `defenders` perd le raid quand aucun défenseur n'est à portée pendant `loseGrace`. `none` ne le perd jamais, il ne finit donc que par une victoire ou à `timeout`                           |
| `loseGrace`       | entier, 20 ou plus     | `600`       | Ticks sans défenseur à portée, après la première vague, avant que le raid soit perdu                                                                                                        |
| `rewardAll`       | booléen                | `false`     | Quand `true`, `points` et `loot` vont à chaque joueur à portée et pas seulement aux défenseurs. `false` : ils ne vont qu'aux défenseurs                                                     |
| `onLogoff`        | texte                  | `pause`     | Quand aucun défenseur n'est en ligne : `pause` maintient le raid pendant `logoffGrace`, `continue` le laisse tourner, `end` l'arrête aussitôt. Un arrêt ne verse rien et n'exécute rien     |
| `logoffGrace`     | entier, 20 ou plus     | `1200`      | Ticks pendant lesquels un raid en pause attend un défenseur avant de s'arrêter                                                                                                              |
| `follow`          | booléen                | `true`      | `true` : pour un raid `player`, le centre du raid suit le joueur. `false` : le centre reste là où il a été placé                                                                            |
| `hostileToAll`    | booléen                | `true`      | `true` : les pillards attaquent aussi les joueurs qui ne sont pas défenseurs, quand ils les voient. `false` : ils n'attaquent que les défenseurs                                            |
| `insideSpawn`     | booléen                | `false`     | `true` : ajoute une dernière tentative de faire apparaître une vague au centre quand les deux anneaux ne trouvent aucun emplacement. `false` : aucune tentative de ce genre n'est faite     |
| `breakClaimed`    | texte                  | `protect`   | `protect` laisse debout les portes en terrain revendiqué. `allow` les laisse briser aux pillards là où la revendication appartient au propriétaire du raid, toujours soumis à `mobGriefing` |
| `breakable`       | liste de noms de blocs | aucun       | Blocs que les pillards brisent en plus des portes en bois. Une trappe ouverte n'est pas brisée. Un nom qu'aucun registre ne connaît est écarté                                              |

---

## Cartes

*modes de jeu*

`<namespace>/cards/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier est une règle, et son id est `<namespace>:<nom du fichier>`. Une règle attend un déclencheur, vérifie son `when`, et montre une carte à son public ; elle peut aussi exécuter une fonction. Rien n'a besoin d'être installé côté client : un joueur sans le mod reçoit une carte de coin sous forme de lignes de chat et une carte centrale sous forme de titre.

Chaque message que ce mod dit lui-même est une règle intégrée, listée plus bas. Un pack en modifie une en écrivant un fichier portant cet id, `rdpl/cards/<nom>.json`, qui n'a besoin d'aucun déclencheur : ce qu'il omet reste comme aujourd'hui, et `{text}` représente le message que le mod aurait dit. Un pack qui n'en écrit aucune voit chaque message comme avant.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#minecraft:is_badlands"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": { "timeFrom": 0, "timeTo": 12000, "biomes": ["minecraft:desert"], "dayAtLeast": 3, "advancement": "minecraft:story/mine_stone", "gameMode": "survival", "team": "red", "objective": "kills", "scoreAtLeast": 5 },
  "repeat": "once_per_player"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30,
  "audience": "player",
  "runs": "mypack:card_shown"
}
```

Le deuxième fichier, enregistré sous `rdpl/cards/gate_blocked.json`, transforme la ligne rouge de la barre d'action qu'affiche un passage fermé en une carte avec une icône et une seconde ligne, et ne la montre qu'une fois toutes les trente secondes au plus.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

Le troisième accueille un joueur à sa première connexion avec une carte centrale sans panneau derrière elle, seulement son texte et l'ombre du texte, dessinés dans la police propre au pack.

### Déclencheurs

*cartes*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

`login` se déclenche à chaque connexion, `first_join` seulement à la première. La commande `/rdplserver card mypack:found Steve item=Ruby value=50` affiche la deuxième carte, avec `{item}` et `{value}` remplacés par les valeurs des paires `key=value`.

| Déclencheur          | Requiert                  | Se déclenche quand                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | rien                      | `/rdplserver card <rule> [players]` est exécutée. La commande ignore `when`, `repeat` et `cooldown`, et exécute toujours `runs`. Toute règle peut être montrée ainsi, quel que soit son déclencheur                                                                                                                                                                                                                                                                                                                              |
| `first_join`         | rien                      | Un joueur rejoint le monde pour la première fois                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `login`              | rien                      | Un joueur se connecte, à chaque fois et pas seulement la première. `runs` s'exécute comme pour tout autre déclencheur                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dimension_enter`    | `dimension`               | Un joueur arrive dans cette dimension                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `biome_enter`        | `biomes`                  | Un joueur entre dans l'un de ces biomes en venant d'ailleurs                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structure_enter`    | `structures`              | Un joueur entre dans l'une de ces structures depuis l'extérieur                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `advancement`        | `advancement`             | Un joueur obtient ce progrès                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `time_of_day`        | `time`                    | L'horloge du jour passe ce tick, de `0` à `23999` sur la même échelle que `time.windows`, ramenée à la `dayLength` de la dimension, tant que des joueurs sont dans la dimension. Une dimension avec `fixedTime` ne le déclenche jamais. Une horloge réglée par une commande ou un lit ne compte pas                                                                                                                                                                                                                              |
| `day`                | rien, ou `day`            | Un nouveau jour commence dans la dimension ; avec `day`, seulement ce jour-là                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `craft`              | `item`                    | Un joueur fabrique cet objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pickup`             | `item`                    | Un joueur ramasse cet objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `kill`               | `entity`                  | Un joueur tue cette entité, ou la `count`-ième d'entre elles                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `respawn`            | rien                      | Un joueur réapparaît après être mort                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `death`              | rien                      | Un joueur meurt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `y_level`            | `below` ou `above`        | Un joueur passe sous ou au-dessus de cette hauteur                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `play_time`          | `minutes`                 | Le temps d'un joueur dans le monde atteint ce nombre de minutes, compté depuis la fermeture de l'introduction du monde, ou depuis la connexion quand aucune introduction ne lui est montrée                                                                                                                                                                                                                                                                                                                                      |
| `roll`               | rien, ou `roll`           | Un joueur lance avec `/rdplserver game` ou avec un objet avec `rolls`. Avec `roll`, seul ce lancer la déclenche, et `atLeast` et `atMost` bornent le total                                                                                                                                                                                                                                                                                                                                                                       |
| `order_done`         | rien, ou `order`          | Un ordre de travail est rempli, une fois pour chaque joueur qu'il récompense. Avec `order`, seul un ordre portant ce mot de `sign` la déclenche                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_activate`   | rien                      | Un joueur active un relais d'un clic droit. `portway` ou `network` la limite à l'un d'eux                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway_travel`     | rien                      | Un voyage a passé toutes les vérifications et va avoir lieu, avant que le joueur ne bouge                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway_arrive`     | rien                      | Un joueur est arrivé par un relais                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `portway_refused`    | rien                      | Un relais ou un objet de voyage renvoie un joueur. `reason` dit pourquoi                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `portway_paid`       | rien                      | Un voyage a prélevé un prix non nul                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `portway_forget`     | rien                      | Une étape quitte la liste d'un joueur, parce qu'il l'a oubliée, qu'une commande l'a retirée ou que le relais avait disparu                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway_bind`       | rien                      | Un joueur lie un objet de voyage à un relais                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `score`              | `objective`               | Le score d'un joueur dans cet objectif atteint `score`                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `exposure_level`     | rien, ou `exposure`       | Le niveau d'un joueur dans un danger change, à la hausse ou à la baisse. Avec `exposure`, seulement ce danger ; avec `level`, seulement un changement qui atteint ce niveau. La première vérification après une connexion ne la déclenche jamais                                                                                                                                                                                                                                                                                 |
| `raid_won`           | rien, ou `raid`           | Un raid est gagné, une fois pour chaque joueur à portée. Avec `raid`, seul ce raid le déclenche                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `raid_lost`          | rien, ou `raid`           | Un raid est perdu, une fois pour chaque joueur à portée. Avec `raid`, seul ce raid le déclenche                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `downed`             | rien                      | Un membre d'un camp avec `down` tombe à terre au lieu de mourir                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `revived`            | rien                      | Un coéquipier réanime un joueur à terre. La carte va au joueur réanimé                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environment_change` | rien, ou `environment`    | Un environnement s'active dans une dimension, par une commande ou une saison, ou `default` revient : une fois pour chaque joueur s'y trouvant, ou une fois pour l'`audience`. Avec `environment`, seulement cet environnement. Avec `change` réglé sur `leave`, il se déclenche à l'extinction d'un environnement, et `both` se déclenche dans les deux cas. Charger un monde enregistré ne le déclenche jamais                                                                                                                  |
| `worn`               | `when.worn`               | Non un instant mais une jauge : tant qu'un joueur porte l'objet `when.worn`, la carte lui est de nouveau montrée toutes les `every` ticks. Voir plus bas. Une règle sans `when.worn` est ignorée et le journal le signale                                                                                                                                                                                                                                                                                                        |
| `round_start`        | rien                      | Une manche s'ouvre, après le compte à rebours : une fois pour chaque joueur, ou une fois pour l'`audience`. Elle suit une réinitialisation comme `/rdplserver round start`                                                                                                                                                                                                                                                                                                                                                       |
| `cave_region_enter`  | `caveRegions`             | Un joueur entre dans une de ces régions de grotte depuis l'extérieur                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `consume`            | `item`                    | Un joueur finit d'utiliser cet objet, comme manger, boire ou finir une potion                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `smelt`              | `item`                    | Un joueur retire cet objet d'un four                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `toss`               | `item`                    | Un joueur lâche cet objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `harvest`            | rien, ou `item`           | Un joueur récolte une culture mûre par clic droit, voir Récolte par clic droit. Avec `item`, seulement l'objet de cette culture, comme `minecraft:wheat`                                                                                                                                                                                                                                                                                                                                                                         |
| `trade`              | rien, ou `item`           | Un joueur conclut un échange avec un villageois. Avec `item`, seulement un échange qui donne cet objet                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `eat`                | rien, ou `item`           | Un joueur finit de manger un aliment. Avec `item`, seulement cet aliment                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`              | rien, ou `item`           | Un joueur ramasse un bloc ou un mob selon les règles de transport, ou le pose. `change` précise lequel : `enter` (par défaut) pour ramasser, `leave` pour poser, `both` pour les deux. Avec `item`, seulement un bloc de cet objet ; un mob transporté n'en a aucun                                                                                                                                                                                                                                                              |
| `player_hurt_entity` | rien, ou `entity`, `rank` | Un joueur blesse une entité vivante, affiché à ce joueur. Avec `entity`, seulement cette entité ou ce type ; avec `rank`, seulement un mob de ce rang. Se déclenche à chaque attaque non bloquée par l'invulnérabilité, donc utilisez `cooldown` ou `repeat` pour éviter les répétitions                                                                                                                                                                                                                                         |
| `entity_hurt_player` | rien, ou `entity`, `rank` | Une entité blesse un joueur, affiché au joueur blessé. `entity` et `rank` décrivent l'attaquant. Les mêmes règles de répétition s'appliquent                                                                                                                                                                                                                                                                                                                                                                                     |
| `raid_start`         | rien, ou `raid`           | Un raid commence, une fois pour chaque joueur à portée. Avec `raid`, seul ce raid le déclenche                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `raid_wave`          | rien, ou `raid`           | Une vague d'un raid arrive, une fois pour chaque joueur à portée. Avec `raid`, seul ce raid le déclenche                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `dialog_pick`        | rien, ou `dialog`         | Un joueur choisit une réponse dans un dialogue, affiché à ce joueur. Avec `dialog`, seul un choix dans ce dialogue le déclenche                                                                                                                                                                                                                                                                                                                                                                                                  |
| `data_change`        | rien, ou `data`           | Une valeur synchronisée change, affichée à chaque joueur en ligne qu'elle atteint : ce joueur pour la valeur d'un joueur, les membres en ligne d'une équipe pour la valeur d'une équipe, chaque joueur en ligne pour celle du monde. Avec `data`, seul un changement de cette valeur le déclenche. Il se déclenche à la fin du tick où le changement est effectué, après le reste du travail de ce tick, donc une règle dont `sets` modifie la valeur qu'elle surveille se redéclenche au tick suivant, jamais dans le même tick |
| `portal_lit`         | rien, ou `portal`         | Un joueur allume un cadre de portail de dimension avec son allumeur. `portal` le limite au bloc de portail de cet id. L'allumage par fluide n'a pas de joueur, donc il n'affiche aucune carte                                                                                                                                                                                                                                                                                                                                    |
| `portal_travel`      | rien, ou `portal`         | Un joueur est sur le point de traverser un bloc de portail de dimension, avant le changement de dimension                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `gate_unlock`        | rien, ou `gate`           | Une porte s'ouvre pour un joueur, par une carte, une commande, un objet ou un script. `gate` la limite à une seule porte, par clé ou par nom de fichier                                                                                                                                                                                                                                                                                                                                                                          |
| `gate_refused`       | rien, ou `gate`           | Une porte refoule un joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gate_spent`         | rien, ou `gate`           | Le temps alloué à un joueur dans une porte est épuisé, ou il tente d'entrer après. Voir `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hearts_change`      | rien, `reward` ou `loss`  | Une récompense ou une perte de cœurs est accordée à un joueur. `reward` correspond à l'`id` de l'entrée, `loss` vaut `true` pour une perte et `false` pour une récompense                                                                                                                                                                                                                                                                                                                                                        |
| `round_end`          | rien                      | Une manche se termine, pour une raison quelconque, une fois ses classements établis : une fois pour chaque joueur en ligne, ou une fois pour l'`audience`. `objective` la limite à la manche d'un seul fichier de score. `{winner}` contient le nom affiché du camp ou du joueur seul en tête de l'objectif de ce fichier de score, et reste vide quand le meilleur score est à égalité (un tirage `tiebreak` ne le remplit pas), quand personne n'a marqué, ou quand la manche a été réinitialisée                              |
| `team_joined`        | rien, ou `team`           | Un joueur rejoint une équipe du pack, par un choix (y compris un tirage), un vote ou une commande. `team` la limite à un id d'équipe. `{team}` et `{teamName}` contiennent l'équipe rejointe                                                                                                                                                                                                                                                                                                                                     |
| `team_left`          | rien, ou `team`           | Un joueur quitte une équipe, passe dans une autre, ou est libéré d'une équipe tirée au sort quand le tirage est refait. `team` la limite à l'équipe quittée. `{team}` et `{teamName}` contiennent l'équipe quittée                                                                                                                                                                                                                                                                                                               |
| `turn_start`         | rien, `group` ou `team`   | Un tour commence, affiché à chaque joueur du groupe dont c'est le tour. `group` le limite à un groupe (un id d'équipe, un tag de mob ou un id d'entité de mob), `team` aux joueurs d'une seule équipe de scoreboard                                                                                                                                                                                                                                                                                                              |
| `board_won`          | rien, ou `game`           | Une partie de plateau se termine par un vainqueur, affichée à chaque joueur en ligne qui tient le camp gagnant. Avec `game`, seul ce fichier de partie le déclenche                                                                                                                                                                                                                                                                                                                                                              |
| `board_lost`         | rien, ou `game`           | Une partie de plateau se termine par un vainqueur, affichée à chaque joueur en ligne qui tient le camp perdant. Avec `game`, seul ce fichier de partie le déclenche                                                                                                                                                                                                                                                                                                                                                              |
| `board_drawn`        | rien, ou `game`           | Une partie de plateau se termine par une égalité, affichée à chaque joueur en ligne qui tient l'un ou l'autre camp. Avec `game`, seul ce fichier de partie le déclenche                                                                                                                                                                                                                                                                                                                                                          |
| `board_move`         | rien, ou `game`           | Un coup est joué dans une partie de plateau, affiché à chaque joueur en ligne qui tient le camp ayant joué. Un coup de l'ordinateur n'est affiché à personne. Avec `game`, seul ce fichier de partie le déclenche                                                                                                                                                                                                                                                                                                                |
| `turn_end`           | rien, `group` ou `team`   | Un tour se termine, qu'il ait expiré, ait été passé ou ait laissé le groupe vide, affiché à chaque joueur du groupe dont c'était le tour. Filtres comme `turn_start`                                                                                                                                                                                                                                                                                                                                                             |
| `structure_respawn`  | rien, ou `structures`     | Une structure à réapparition se réinitialise. Affiché à chaque joueur à moins de `radius` blocs de son origine, `32` par défaut. Avec `structures`, seulement ces structures, par clé                                                                                                                                                                                                                                                                                                                                            |

Les niveaux de danger sont lus à chaque analyse, donc une carte `exposure_level` se déclenche dans le `scanInterval` du danger après le changement.

Biome, structure, hauteur, temps de jeu et score sont vérifiés une fois par seconde pour chaque joueur, et se déclenchent au passage de l'extérieur à l'intérieur, jamais à la première vérification après une connexion. Une règle `time_of_day` ou `day` dont le public n'est pas `player` se déclenche une fois pour la dimension plutôt qu'une fois pour chaque joueur qui s'y trouve.

Une carte qui se déclenche alors qu'un joueur a encore l'introduction du monde ouverte attend et s'affiche à la fermeture de l'introduction, quel que soit son déclencheur, `command` compris. Elle est abandonnée si le joueur part avant.

Une règle `worn` est un compteur en direct, pour une barre de durabilité ou une ligne d'état. Toutes les `every` ticks, elle regarde chaque joueur et, pour celui qui porte l'objet de `when.worn`, n'affiche la carte qu'à ce joueur, quel que soit `audience`. Elle ne s'affiche pas tant que le joueur a l'introduction du monde ouverte. Le reste de `when` et de `dimension` doit toujours être vrai. `repeat` et `cooldown` n'ont aucun sens pour un compteur, et le journal avertit quand ils sont définis ; `sets` et `runs` s'exécutent à chaque rafraîchissement. Porter signifie dans un emplacement d'armure, ou dans un emplacement Curios quand Curios est installé. Le texte de la carte peut utiliser `{worn}`, le nom de l'objet, `{percent}`, la durabilité restante de 0 à 100, `{left}`, les utilisations restantes, `{max}`, la durabilité complète, et `{bar}`, une jauge de dix caractères `|` pour ce qui reste et `.` pour ce qui est utilisé. Un objet sans durabilité affiche 100 pour cent, 0 pour `{left}` et `{max}`, et une barre pleine. Avec `style` `bar`, la ligne se remplace elle-même sur la barre d'action.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Réglages des déclencheurs

*cartes*

```json
{
  "trigger": "kill",
  "dimension": "minecraft:the_nether",
  "biomes": ["minecraft:desert"],
  "structures": ["minecraft:village_plains"],
  "radius": 32,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "count": 3,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 0,
  "above": 64,
  "time": 13000,
  "day": 5,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "heat",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Réglage              | Type                                        | Défaut        | Rôle                                                                                                                                                                                                                                                                                                                    |
| -------------------- | ------------------------------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | texte                                       | aucun, requis | L'un des déclencheurs ci-dessus. Une règle intégrée n'en prend aucun                                                                                                                                                                                                                                                    |
| `dimension`          | texte                                       | aucun         | Un id de dimension comme `minecraft:the_nether` ; un id sans namespace est lu comme `minecraft:`. Pour `dimension_enter`, c'est celle où l'on entre ; pour tout autre déclencheur, elle limite la règle aux joueurs présents dans cette dimension                                                                       |
| `biomes`             | liste                                       | aucun         | Des ids de biomes comme `minecraft:desert`, ou `#tag` pour un tag de biome comme `#minecraft:is_ocean`                                                                                                                                                                                                                  |
| `structures`         | liste                                       | aucun         | Des ids de structures comme `minecraft:village_plains`, ou `#tag` pour un tag de structure comme `#minecraft:village`, qui comptent tant que le joueur se trouve dans l'un de leurs éléments ; ou le nom d'une structure qu'un pack place via `structures`, qui compte dans le rayon `radius` autour de son emplacement |
| `radius`             | entier                                      | `32`          | À quelle distance on est considéré à l'intérieur d'une structure propre à un pack                                                                                                                                                                                                                                       |
| `caveRegions`        | liste                                       | aucun         | Noms de régions de grotte comme `mypack:glowdeep`, pour `cave_region_enter`. Un nom sans espace de noms prend celui de la règle                                                                                                                                                                                         |
| `advancement`        | texte                                       | aucun         | L'id du progrès                                                                                                                                                                                                                                                                                                         |
| `item`               | texte                                       | aucun         | L'objet, écrit comme ailleurs dans un pack, par exemple `minecraft:diamond_sword`                                                                                                                                                                                                                                       |
| `entity`             | texte                                       | aucun         | L'id de l'entité, par exemple `minecraft:zombie`                                                                                                                                                                                                                                                                        |
| `count`              | entier                                      | `1`           | Pour `kill` : combien de victimes il faut. Le compte repart de zéro après le déclenchement de la règle                                                                                                                                                                                                                  |
| `killedBy`           | texte ou liste                              | aucun         | Pour `death` : le tueur doit être l'un de ceux-ci, écrit comme `entities`. Une règle qui le nomme sans rien d'utilisable est ignorée, et le journal le dit                                                                                                                                                              |
| `includeVariants`    | booléen                                     | `false`       | `true` : une variante d'entité compte comme l'entité vanille ou de mod dont elle dérive, dans `entity`, `entities` et `killedBy`. `false` : seul l'id exact compte                                                                                                                                                      |
| `at`                 | texte                                       | `killer`      | Pour `kill` : `killer` évalue `when` là où se tient le joueur, `victim` là où le mob est mort                                                                                                                                                                                                                           |
| `damageType`         | texte ou liste                              | aucun         | Pour `kill` : seule une mise à mort par l'un de ces noms de source de dégâts compte, comme `arrow` ou `fireworks`                                                                                                                                                                                                       |
| `rank`               | texte                                       | aucun         | Pour `kill` : ne compte que la victime d'un mob ayant tiré ce rang de mob. Un nom seul prend l'espace de noms de la carte                                                                                                                                                                                               |
| `raid`               | texte                                       | aucun         | Pour `raid_won` et `raid_lost` : la clé de registre du raid. Vide, tout raid convient                                                                                                                                                                                                                                   |
| `environment`        | texte                                       | aucun         | Pour `environment_change` : le nom de l'environnement qui s'est activé, comme `night`, ou `default`. Sans lui, chaque environnement qui s'active déclenche la règle                                                                                                                                                     |
| `change`             | texte                                       | `enter`       | Pour `environment_change` : `enter` se déclenche quand un environnement s'active, `leave` quand il se désactive, `both` dans les deux cas                                                                                                                                                                               |
| `below`, `above`     | entier                                      | aucun         | Pour `y_level` : la hauteur sous laquelle ou au-dessus de laquelle passer                                                                                                                                                                                                                                               |
| `time`               | entier                                      | `0`           | Pour `time_of_day` : le tick du jour                                                                                                                                                                                                                                                                                    |
| `day`                | entier                                      | aucun         | Pour `day` : l'unique jour où se déclencher. Sans lui, chaque jour                                                                                                                                                                                                                                                      |
| `minutes`            | entier                                      | aucun         | Pour `play_time`                                                                                                                                                                                                                                                                                                        |
| `roll`               | texte                                       | aucun         | Pour `roll` : `coin`, une notation comme `2d6` (`d6` et `1d6` sont identiques) ou le nom d'un dé ou d'un paquet d'un pack. Sans lui, tout lancer déclenche la règle                                                                                                                                                     |
| `drew`               | texte                                       | aucun         | Pour `roll` : le texte de la carte qu'un tirage de paquet doit avoir sorti, exactement comme le paquet la liste. Sans lui, n'importe quelle carte, et tout jet qui n'est pas un tirage de paquet, déclenche la règle. Avec lui, seul un tirage de cette carte la déclenche                                              |
| `order`              | texte                                       | aucun         | Pour `order_done` : le mot de `sign` de l'ordre. Sans lui, chaque ordre rempli déclenche la règle                                                                                                                                                                                                                       |
| `reward`             | texte                                       | aucun         | Pour `hearts_change` : l'`id` de la récompense ou de la perte de cœurs. Sans lui, chaque attribution déclenche la règle                                                                                                                                                                                                 |
| `exposure`           | texte                                       | aucun         | Pour `exposure_level` : le nom de fichier du danger sous `exposures`. Sans lui, chaque danger déclenche la règle                                                                                                                                                                                                        |
| `level`              | entier                                      | aucun         | Pour `exposure_level` : se déclenche seulement quand le niveau du joueur devient celui-ci ; `0` signifie qu'il n'est plus exposé. Sans lui, chaque changement la déclenche                                                                                                                                              |
| `atLeast`, `atMost`  | entier                                      | aucun         | Pour `roll` : le total le plus bas et le plus haut qui déclenche la règle. Une pièce compte 1 pour face et 0 pour pile, un dé ou un paquet d'un pack la place du résultat dans son fichier, à partir de 1                                                                                                               |
| `objective`, `score` | texte, entier                               | aucun, `1`    | Pour `score` : l'objectif et la valeur à atteindre                                                                                                                                                                                                                                                                      |
| `scoreOf`            | texte                                       | `player`      | Pour `score` : `team` lit la ligne de l'équipe du joueur au lieu de sa propre ligne                                                                                                                                                                                                                                     |
| `every`              | entier, ticks                               | `40`          | Pour `worn` : nombre de ticks entre deux rafraîchissements de la jauge. Une valeur qui n'est pas un multiple de 20 est arrondie au multiple suivant, et le journal l'indique. La plus petite est `20`                                                                                                                   |
| `portway`            | texte                                       | aucun         | Pour les triggers `portway_*` : l'id de bloc du relais, comme `mypack:northgate`. Sans lui, tout relais convient                                                                                                                                                                                                        |
| `portal`             | texte                                       | aucun         | Pour `portal_lit` et `portal_travel` : l'id de bloc du portail, par exemple `mypack:ember_portal`. Sans lui, tout portail                                                                                                                                                                                               |
| `gate`               | texte                                       | aucun         | Pour `gate_unlock`, `gate_refused` et `gate_spent` : la clé de la porte, par exemple `mypack:ember`, ou son nom de fichier. Sans lui, toute porte                                                                                                                                                                       |
| `group`              | texte                                       | aucun         | Pour `turn_start` et `turn_end` : le groupe de tour, un id d'équipe, un tag de mob ou un id d'entité de mob. Sans lui, chaque groupe déclenche la règle                                                                                                                                                                 |
| `network`            | texte                                       | aucun         | Pour les triggers `portway_*` : le réseau du relais. Sans lui, tout réseau convient                                                                                                                                                                                                                                     |
| `reason`             | texte                                       | aucun         | Pour `portway_refused` : `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` ou `item`. Pour `portway_forget` : `gone`, `player` ou `command`. Sans lui, toute raison convient                                                                                                                      |
| `requires`           | liste d'ids de mod ou de namespaces de pack | aucun         | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                                        |

### Quand

*cartes*

`when` regroupe des conditions qui doivent toutes être vraies au moment où le déclencheur se produit.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "minecraft:overworld", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

| Réglage                     | Type           | Ce qui est vérifié                                                                                                                                                                                                                                   |
| --------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomes`                    | liste          | Le joueur se trouve dans l'un de ces biomes, écrits comme pour le déclencheur                                                                                                                                                                        |
| `environments`              | liste          | L'un de ces environnements est actif dans la dimension du joueur, `default` compris                                                                                                                                                                  |
| `season`                    | liste          | La dimension est dans l'une de ces saisons d'après l'horloge des saisons, même si un environnement a été changé à la main. Le nom d'une saison est le premier nom d'environnement d'une entrée de `order` des saisons                                |
| `dimension`                 | texte          | La dimension dont `season` lit la saison, un identifiant de dimension tel que `minecraft:overworld`. Sans lui, c'est la dimension du joueur                                                                                                          |
| `dimensionIs`               | liste          | Le joueur se trouve dans l'une de ces dimensions, chacune sous forme d'identifiant de dimension tel que `minecraft:the_nether`. `dimension` ne fait que choisir l'horloge des saisons, donc ceci teste où se trouve le joueur                        |
| `structures`, `radius`      | liste, entier  | Le joueur se trouve dans l'une de ces structures, écrites comme pour le réglage `structures` d'une carte. `radius` (par défaut `32`) est la distance à partir de laquelle on est considéré comme à l'intérieur de la structure propre d'un pack      |
| `caveRegions`               | liste          | Le joueur se trouve dans l'une de ces régions de grotte, comme `mypack:glowdeep`. Un nom sans espace de noms prend celui du fichier                                                                                                                  |
| `gate`                      | liste          | Chaque porte nommée, par sa clé ou son nom de fichier, est ouverte pour le joueur. Une porte inexistante compte comme fermée                                                                                                                         |
| `tag`                       | liste          | Le joueur possède chacun de ces tags de scoreboard, tels que posés avec `/tag`                                                                                                                                                                       |
| `noTag`                     | liste          | Le joueur n'a aucun de ces tags de scoreboard                                                                                                                                                                                                        |
| `holds`                     | objet          | Le joueur tient l'objet dans l'une ou l'autre main : `{ "item": "minecraft:diamond", "count": 2 }`. `item` s'écrit comme ailleurs dans un pack, `count` vaut `1` par défaut et indique combien la pile doit en avoir                                 |
| `timeFrom`, `timeTo`        | entier         | L'horloge du jour est dans cette fenêtre, qui peut passer minuit, comme `13000` à `1000`                                                                                                                                                             |
| `dayAtLeast`                | entier         | Le numéro du jour est au moins celui-ci                                                                                                                                                                                                              |
| `advancement`               | texte          | Le joueur a ce progrès                                                                                                                                                                                                                               |
| `portway`, `network`        | texte          | Le joueur a dans sa liste, ou parmi les relais globaux, un relais de cet id de bloc ou de ce réseau. L'un ou l'autre peut manquer                                                                                                                    |
| `via`                       | texte          | Seulement pour une règle `dimension_enter` : comment le joueur y est arrivé, `portal`, `portway` ou `command`. Un changement de dimension que rien d'autre ne revendique, comme `/tp`, compte comme `command`. Sans lui, n'importe quel moyen compte |
| `gameMode`                  | texte          | Le joueur est dans ce mode de jeu : `survival`, `creative`, `adventure` ou `spectator`                                                                                                                                                               |
| `notTeam`                   | texte ou liste | Le joueur n'est dans aucune de ces équipes de scoreboard                                                                                                                                                                                             |
| `anyTeam`                   | booléen        | `true` : le joueur est dans une équipe de scoreboard quelconque                                                                                                                                                                                      |
| `team`                      | texte          | Le joueur est dans cette équipe du tableau des scores                                                                                                                                                                                                |
| `dietAtLeast`               | entier         | Les repas mémorisés du joueur comptent au moins autant d'aliments différents, ou avec `dietCount` `lifetime` chaque aliment que le joueur a déjà mangé (demande un fichier de Variété alimentaire)                                                   |
| `dietCount`                 | texte          | `memory` (défaut) ou `lifetime` : ce que compte `dietAtLeast`                                                                                                                                                                                        |
| `scoreOf`                   | texte          | `player` (par défaut) ou `team` : la ligne de l'objectif que lit `scoreAtLeast`, celle du joueur ou celle de son équipe                                                                                                                              |
| `objective`, `scoreAtLeast` | texte, entier  | Le score du joueur dans l'objectif est au moins celui-ci                                                                                                                                                                                             |
| `worn`                      | texte          | Le joueur porte cet objet dans un emplacement d'armure, ou dans un emplacement Curios quand Curios est installé. Écrit comme un objet ailleurs dans un pack, comme `minecraft:iron_helmet`. Le déclencheur `worn` en a besoin                        |
| `data`                      | objet ou liste | Chacune de ces vérifications de valeur synchronisée est vraie. Voir [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées)                                                                                                       |

### La carte

*cartes*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "sound": "minecraft:block.note_block.chime"
}
```

Une carte accepte les membres de script à côté de son `runs`, dans le même objet : `scriptFile` ou `script`, `args` et `include`. Un script de carte qui renvoie `"cancel"` arrête la carte, et sa fonction ne s'exécute pas, puisque le script s'exécute avant la fonction sur une carte. Le `when` de la carte accepte aussi un membre `script`. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Réglage      | Type    | Défaut           | Rôle                                                                                                                                                                                                                                                                                                                        |
| ------------ | ------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | texte   | aucun            | La première ligne, dessinée plus grande sur une carte centrale                                                                                                                                                                                                                                                              |
| `lines`      | liste   | aucun            | Jusqu'à seize lignes. Une règle a besoin d'un titre ou de lignes, sauf si elle est intégrée. `{player}`, `{dim}`, `{biome}` et `{day}` sont remplacés ; `{text}` est le message intégré, et sur une ligne à lui seul il donne toutes ses lignes                                                                             |
| `style`      | texte   | `corner`         | `corner` est la carte en bas à droite qu'affiche `saysCard` ; `center` est une carte au milieu de l'écran ; `chat` est du chat ; `bar` est la barre d'action                                                                                                                                                                |
| `icon`       | texte   | `saysIcon`       | Un objet dessiné sur une carte de coin. Vide : n'en dessine aucun                                                                                                                                                                                                                                                           |
| `color`      | texte   | `saysColor`      | La couleur de fond de la carte en hexadécimal                                                                                                                                                                                                                                                                               |
| `image`      | texte   | `saysImage`      | Un PNG des assets client du pack, étiré sur la carte comme fond                                                                                                                                                                                                                                                             |
| `background` | booléen | `saysBackground` | `true` : le panneau, sa bordure et la bande de couleur sont dessinés. `false` supprime le panneau, sa bordure et la bande de couleur ; le texte garde son ombre, et une `image` se dessine toujours                                                                                                                         |
| `font`       | texte   | `saysFont`       | La police dans laquelle le texte de la carte est dessiné, sous la forme `namespace:name`. Vide : utilise la police RDPL                                                                                                                                                                                                     |
| `ticks`      | entier  | `0`              | Durée de présence de la carte, fondu compris. `0` garde les 160 habituels                                                                                                                                                                                                                                                   |
| `sound`      | texte   | aucun            | Identifiant de son, comme `minecraft:entity.player.levelup`, joué à chaque joueur à qui la carte est montrée. Vide, aucun son n'est joué                                                                                                                                                                                    |
| `audience`   | texte   | `player`         | Qui la voit : `player`, `everyone`, `dimension` (tous les joueurs de la dimension du joueur) ou `team` (l'équipe du tableau des scores du joueur)                                                                                                                                                                           |
| `repeat`     | texte   | `always`         | `always`, `once_per_player`, `once_per_world` ou `once_per_session` (de nouveau après la reconnexion du joueur)                                                                                                                                                                                                             |
| `cooldown`   | entier  | `0`              | Secondes avant que la règle se déclenche de nouveau pour le même joueur                                                                                                                                                                                                                                                     |
| `runs`       | texte   | aucun            | Une fonction exécutée en tant que le joueur quand la règle se déclenche                                                                                                                                                                                                                                                     |
| `sets`       | objet   | aucun            | Valeurs synchronisées à définir pour le joueur concerné par la règle, sous forme de `name: value`. Voir [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées)                                                                                                                                          |
| `worldSets`  | objet   | aucun            | Valeurs synchronisées à définir pour le monde entier, sous la même forme                                                                                                                                                                                                                                                    |
| `teamSets`   | objet   | aucun            | Valeurs synchronisées à définir pour l'équipe du joueur pour qui la règle se déclenche, sous la même forme                                                                                                                                                                                                                  |
| `points`     | objet   | aucun            | `objective` et `amount` (par défaut `1`) : à chaque déclenchement de la règle, le joueur reçoit `amount` sur l'objectif du fichier de score, comme le fait un kill, de sorte que les totaux d'équipe, `endsAtScore` et une manche terminée s'appliquent. Un objectif qu'aucun fichier de score ne conserve ne rapporte rien |
| `loot`       | texte   | aucun            | Une table de butin tirée pour le joueur à qui la carte est montrée, à chaque déclenchement. Vide ne tire rien                                                                                                                                                                                                               |
| `dialog`     | texte   | aucun            | Pour une règle `dialog_pick`, un identifiant de dialogue : seul un choix dans ce dialogue la déclenche                                                                                                                                                                                                                      |

Une carte de coin passe dans le chat quand `saysCard` est `false`. Ce qu'un joueur a vu est conservé avec le joueur, et survit donc à la mort et au changement de dimension ; `once_per_world` est conservé avec le monde.

`sets` et `worldSets` s'appliquent quand la règle se déclenche, après que ses conditions sont vérifiées et avant que la carte ne soit construite, de sorte que le texte propre à la carte montre déjà les nouvelles valeurs. `title` et `lines` peuvent afficher une valeur synchronisée avec `{data:name|fallback}`, voir [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées).

La police RDPL, `resourcedatapackloader:rdpl`, est celle de tous les textes par défaut : cartes, messages Says, notes d'accueil et d'attente, introduction du monde, ainsi que menus, chat, HUD et infobulles du jeu. Ses variantes gras et italique sont `resourcedatapackloader:rdpl_bold` et `resourcedatapackloader:rdpl_italic`. Les lettres de la table d'enchantement restent celles du jeu.

RDPL fournit ces polices et ces caractères. Le `font` d'une carte, d'une note ou d'une introduction peut nommer une police RDPL par son nom court, ou par son id complet :

| Nom                                                   | Ce qu'il dessine                                                                                                                                                                                                                           |
| ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl` (ou `resourcedatapackloader:rdpl`)             | La police RDPL, avec le cyrillique (U+0400 à U+04FF) et l'alphabet runique (U+16A0 à U+16F8)                                                                                                                                               |
| `rdpl_runic` (ou `resourcedatapackloader:rdpl_runic`) | Un chiffrement runique : les lettres A à Z et a à z sont dessinées en runes, et tout autre caractère est dessiné dans la police RDPL. Un segment en gras est dessiné en `rdpl_runic_bold` et un segment en italique en `rdpl_runic_italic` |
| Runes, U+16A0 à U+16F8                                | Écrites comme les caractères runiques eux-mêmes (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), dans tout texte que dessine la police RDPL, chat compris ; les passages en gras et en italique gardent leur variante                                                        |

Une police de carte est une définition de police dans `assets/<namespace>/font/<name>.json`, au même format que les polices du jeu, et la carte est dimensionnée d'après les largeurs de cette police. Un fournisseur `bitmap` dont le `file` est `<namespace>:font/<name>.png` et dont les `chars` sont les seize lignes de l'`ascii.png` du jeu lit le même PNG que celui utilisé par la 1.12.2 dans `assets/<namespace>/textures/font/<name>.png`, si bien qu'un seul pack dessine les mêmes lettres sur les trois versions. `minecraft:default` désigne la police du jeu. Une police qu'aucun pack ne possède retombe sur la police du jeu, avec un avertissement dans `rdpl.log`.

Un pack modifie la police RDPL en fournissant son propre `assets/resourcedatapackloader/font/rdpl.json`, ou les PNG sous `assets/resourcedatapackloader/textures/font/` dont elle se sert ; l'un ou l'autre la remplace partout, texte du jeu compris. Le texte du jeu utilise la police RDPL parce que le mod fournit `assets/minecraft/font/default.json` avec la police RDPL en premier et les polices propres au jeu ensuite pour tous les autres caractères. Le `assets/minecraft/font/default.json` d'un pack est lu avant celui du mod, donc une copie de celui de vanilla rend au texte du jeu sa propre police ; le texte propre à RDPL garde la police RDPL sauf si `saysFont` vaut `minecraft:default`.

Les titres et lignes de carte, les messages Says et les notes d'accueil et d'attente acceptent les marques en ligne du tableau sous Introduction au monde, Mise en forme du texte : gras, italique, gras italique, barré, code, liens et segments runiques. Un segment en gras est dessiné dans la variante `_bold` de la police et un segment en italique dans sa variante `_italic` ; pour une police sans cette variante, le segment prend le style gras ou italique du jeu, et la carte est dimensionnée d'après les segments tels que dessinés. Les joueurs sans le mod reçoivent les mêmes marques sous forme de mise en forme du chat, et un segment runique sous forme de ses lettres ordinaires.

### Règles intégrées

*cartes*

| Id                       | Le message                                                                          | Origine du texte                                                                                                                       |
| ------------------------ | ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Un passage s'ouvre                                                                  | `unlockedMessage` dans [Passages](06-the-world.md#passages)                                                                            |
| `rdpl:gate_blocked`      | Un passage fermé repousse un joueur, dans la barre d'action                         | `blockedMessage` dans [Passages](06-the-world.md#passages)                                                                             |
| `rdpl:gate_stay`         | Le temps restant dans la dimension d'un passage, dans la barre d'action             | `stayMessage` dans [Passages](06-the-world.md#passages)                                                                                |
| `rdpl:gate_expired`      | Le temps d'un passage est épuisé, ou un joueur est renvoyé pour cela                | `onExpire.message` dans [Passages](06-the-world.md#passages)                                                                           |
| `rdpl:gate_loot_left`    | Un butin marqué reste sur place quand un joueur quitte la dimension d'un passage    | `dropOnLeave.message` dans [Passages](06-the-world.md#passages)                                                                        |
| `rdpl:portway_activated` | Un joueur ajoute un relais à sa liste, dans la barre d'action                       | le fichier de langue                                                                                                                   |
| `rdpl:portway_refused`   | Un relais renvoie un joueur, dans la barre d'action                                 | le fichier de langue                                                                                                                   |
| `rdpl:portway_forgot`    | Une étape quitte la liste d'un joueur, dans la barre d'action                       | le fichier de langue                                                                                                                   |
| `rdpl:team_joined`       | Un joueur rejoint un camp                                                           | le `displayName` du camp                                                                                                               |
| `rdpl:team_lead`         | Le chef d'un camp échoit à un joueur                                                | `leadSays` dans [Équipes](#équipes)                                                                                                    |
| `rdpl:team_picked`       | Un joueur est choisi pour un camp                                                   | le `displayName` du camp                                                                                                               |
| `rdpl:team_round_ended`  | La manche est terminée, un joueur est donc déplacé vers un camp                     | le `displayName` du camp                                                                                                               |
| `rdpl:downed`            | Un joueur tombe à terre au lieu de mourir                                           | `down.says` dans [Équipes](#équipes)                                                                                                   |
| `rdpl:revived`           | Un coéquipier réanime un joueur à terre                                             | `down.revivedSays` dans [Équipes](#équipes)                                                                                            |
| `rdpl:lobby_joins`       | Un joueur qui se connecte en cours de manche est envoyé au hall d'attente           | `opens.joinsSays` dans [Le hall d'attente](#le-hall-dattente)                                                                          |
| `rdpl:lobby_note`        | La ligne du hall d'attente au milieu de l'écran                                     | `opens.says`, `opens.leaderSays` dans [Le hall d'attente](#le-hall-dattente)                                                           |
| `rdpl:scoring_results`   | Le classement en fin de manche, pour chaque joueur                                  | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` dans [Résultats](#résultats) |
| `rdpl:scoring_out`       | Un joueur éliminé                                                                   | `ends.outSays` dans [Comment une manche se termine](#comment-une-manche-se-termine)                                                    |
| `rdpl:reset_lead`        | Le chef réinitialise la manche                                                      | `reset.leadSays` dans [Réinitialiser une manche](#réinitialiser-une-manche)                                                            |
| `rdpl:reset_vote`        | Un vote de réinitialisation est lancé                                               | `reset.voteSays`                                                                                                                       |
| `rdpl:reset_pass`        | Le vote est adopté                                                                  | `reset.passSays`                                                                                                                       |
| `rdpl:reset_fail`        | Le vote échoue                                                                      | `reset.failSays`                                                                                                                       |
| `rdpl:anvil_waits`       | Le travail d'une enclume attend un progrès                                          | [Travail à l'enclume](04-crafting-loot-and-trade.md#travail-à-lenclume)                                                                |
| `rdpl:threat`            | La bande de menace d'un joueur change                                               | `threatSays`                                                                                                                           |
| `rdpl:prospect`          | Chaque ligne que rapporte une trouvaille de prospection                             | la trouvaille                                                                                                                          |
| `rdpl:prospect_none`     | La prospection n'a rien trouvé                                                      | le fichier de langue                                                                                                                   |
| `rdpl:board_result`      | Une partie de plateau se termine                                                    | le fichier de langue                                                                                                                   |
| `rdpl:pregen_ended`      | La prégénération se termine ou s'arrête                                             | `pregenFinishedSays`, `pregenStoppedSays` dans [Prégénération](07-generating-the-world.md#prégénération)                               |
| `rdpl:pregen_running`    | La ligne de progression que voit un joueur qui se connecte pendant la prégénération | `pregenRunningSays`                                                                                                                    |

`welcomeSays` n'est pas une règle et garde son logo ; une règle `first_join` ou `dimension_enter` s'y ajoute. Les décomptes et totaux d'une manche dans la barre d'action restent tels que leurs réglages les font.

## Dialogues

*modes de jeu*

`<namespace>/dialogs/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier est un dialogue, et son id est `<namespace>:<nom du fichier>`. Une variante d'entité ouvre un dialogue par sa clé `dialog` : un clic droit sur cette entité affiche alors le nœud `start` du dialogue, à la place de ce que l'entité fait d'habitude sur un clic droit, comme l'écran d'échange d'un villageois.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

La première réponse mène au nœud `who`, qui a son propre `title` et une réponse pour revenir. La deuxième exécute une fonction et montre une carte. La troisième reste cachée tant que le joueur n'est pas en mode aventure, et la dernière n'a pas de `goto`, donc elle termine la conversation.

### Clés du dialogue

*dialogues*

`opens` et `closes` acceptent la forme objet, avec `runs` et les membres de script à côté. Une réponse accepte les membres de script à plat, à côté de son `runs`. Une réponse dont le script renvoie `"cancel"` refuse le choix et redessine le nœud, et sa fonction ne s'exécute pas. Le `when` d'un départ et le `when` d'une réponse acceptent aussi un membre `script`. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Une réponse d'un nœud peut porter son propre script de la même façon :

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Réglage           | Type                                        | Défaut                | Rôle                                                                                                                                                                                                                                                                              |
| ----------------- | ------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | texte                                       | aucun, requis         | Le nom du nœud où s'ouvre une conversation. Un dialogue dont le `start` n'est aucun de ses nœuds est écarté                                                                                                                                                                       |
| `nodes`           | objet                                       | aucun, requis         | Les nœuds, chacun sous son propre nom. Jusqu'à 64                                                                                                                                                                                                                                 |
| `title`           | texte                                       | le nom de la variante | La première ligne du panneau. `{npc}` est le nom de l'entité                                                                                                                                                                                                                      |
| `icon`            | texte                                       | `saysIcon`            | Comme sur une carte, voir [La carte](#la-carte)                                                                                                                                                                                                                                   |
| `color`           | texte                                       | `saysColor`           | Comme sur une carte, voir [La carte](#la-carte)                                                                                                                                                                                                                                   |
| `image`           | texte                                       | `saysImage`           | Comme sur une carte, voir [La carte](#la-carte)                                                                                                                                                                                                                                   |
| `background`      | booléen                                     | `saysBackground`      | `true` : comme sur une carte, voir [La carte](#la-carte). `false` : ni panneau, ni bordure, ni bande de couleur ne sont dessinés                                                                                                                                                  |
| `font`            | texte                                       | `saysFont`            | Comme sur une carte, voir [La carte](#la-carte)                                                                                                                                                                                                                                   |
| `titleColor`      | texte                                       | `FFFFFF`              | La couleur du titre, en hexadécimal                                                                                                                                                                                                                                               |
| `textColor`       | texte                                       | `E8E8E8`              | La couleur des lignes de texte, en hexadécimal                                                                                                                                                                                                                                    |
| `replyColor`      | texte                                       | `FFFFFF`              | La couleur des réponses, en hexadécimal                                                                                                                                                                                                                                           |
| `hoverColor`      | texte                                       | `FFFF55`              | La couleur de la réponse sous le pointeur, en hexadécimal                                                                                                                                                                                                                         |
| `hoverBackground` | texte                                       | `FFFFFF`              | La couleur de la bande derrière la réponse sous le pointeur, en hexadécimal. Elle est dessinée en transparence                                                                                                                                                                    |
| `history`         | booléen                                     | `true`                | `true` affiche les boutons `<` et `>` pour revenir aux lignes déjà montrées dans ce dialogue. `false` les retire                                                                                                                                                                  |
| `requires`        | liste d'ids de mod ou de namespaces de pack | aucun                 | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                  |
| `starts`          | liste d'objets                              | aucun                 | Chaque entrée est `{ "node", "when" }`, le `when` comme dans [Quand](#quand). La première entrée dont le `when` tient, ou qui n'en a pas, choisit le nœud où s'ouvre la discussion. `node` doit nommer l'un des nœuds. Si aucune entrée ne tient, la discussion s'ouvre à `start` |
| `closes`          | identifiant de fonction                     | aucun                 | Exécutée en tant que le joueur quand la discussion se termine, quelle que soit la façon dont elle finit                                                                                                                                                                           |

### Clés du nœud

*dialogues*

| Réglage   | Type  | Défaut               | Rôle                                                                                                                               |
| --------- | ----- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `title`   | texte | le titre du dialogue | Remplace le `title` du dialogue tant que ce nœud est affiché                                                                       |
| `lines`   | liste | aucun                | Jusqu'à seize lignes. `{player}`, `{npc}`, `{dim}`, `{biome}` et `{day}` sont remplacés                                            |
| `replies` | liste | aucun                | Jusqu'à huit réponses, affichées en liste numérotée. Un nœud sans réponse n'affiche que ses lignes, et la conversation s'arrête là |

### Clés de la réponse

*dialogues*

| Réglage     | Type    | Défaut             | Rôle                                                                                                                                                                                                                                                                                                                                                          |
| ----------- | ------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`      | texte   | aucun, requis      | La réponse telle que le joueur la lit. Une réponse sans `text` est écartée                                                                                                                                                                                                                                                                                    |
| `goto`      | texte   | aucun              | Le nœud suivant, par son nom. Une réponse dont le `goto` ne nomme aucun nœud est écartée                                                                                                                                                                                                                                                                      |
| `card`      | texte   | aucun              | L'id d'une règle de [Cartes](#cartes), montrée quand la réponse est choisie. Son `when`, son `repeat` et son `cooldown` sont ignorés, et son `runs` s'exécute quand même                                                                                                                                                                                      |
| `runs`      | texte   | aucun              | Une fonction exécutée en tant que le joueur quand la réponse est choisie. C'est ainsi qu'une réponse exécute des commandes                                                                                                                                                                                                                                    |
| `takes`     | objet   | aucun              | Un objet que la réponse prend, comme `{ "item", "count" }`, `count` valant 1 par défaut. La réponse est cachée à un joueur qui ne l'a pas. Lors d'un choix, le joueur est vérifié à nouveau, et le nœud est de nouveau affiché s'il ne l'a plus, sinon l'objet est pris. Un objet qui ne désigne rien d'utilisable ignore la réponse et journalise une erreur |
| `loot`      | texte   | aucun              | Une table de butin tirée pour le joueur qui a choisi, après `runs` et `card` du choix                                                                                                                                                                                                                                                                         |
| `when`      | objet   | aucun              | Les conditions de [Quand](#quand). Une réponse qui ne les remplit pas est cachée                                                                                                                                                                                                                                                                              |
| `close`     | booléen | `true` sans `goto` | `true` : termine la conversation après le choix. Sans effet quand `goto` est défini. `false` : la conversation reste ouverte après le choix                                                                                                                                                                                                                   |
| `trade`     | booléen | `false`            | `true` : ouvre les échanges du locuteur après le choix et termine la discussion, donc `goto` est ignoré. Un locuteur qui n'est pas marchand ou qui est déjà en train de commercer n'ouvre rien, et la discussion se termine quand même. `false` : aucun échange n'est ouvert                                                                                  |
| `sets`      | objet   | aucun              | Valeurs synchronisées à définir pour le joueur qui a choisi, sous forme de `name: value`. Voir [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées)                                                                                                                                                                                     |
| `worldSets` | objet   | aucun              | Valeurs synchronisées à définir pour le monde entier, sous la même forme                                                                                                                                                                                                                                                                                      |
| `teamSets`  | objet   | aucun              | Valeurs synchronisées à définir pour l'équipe du joueur pour qui la règle se déclenche, sous la même forme                                                                                                                                                                                                                                                    |

Un choix exécute d'abord `runs`, montre ensuite `card`, puis passe à `goto` ou termine la conversation. Un dialogue ne garde aucun état : il n'est pas enregistré, et une conversation fermée, ou coupée par la déconnexion du joueur, ne peut pas être reprise. Une branche qui doit retenir quelque chose attribue un score ou une étiquette dans sa fonction.

Un choix définit d'abord `sets` et `worldSets`, puis exécute `runs`. Un `title` de dialogue, un `title` et des `lines` de nœud, et un `text` de réponse peuvent afficher une valeur synchronisée avec `{data:name|fallback}`, et `when` sur une réponse peut en tester une avec `data`, voir [Données synchronisées](05-creatures-and-hazards.md#données-synchronisées). Un nœud affiche les valeurs telles qu'elles sont au moment de son dessin, de sorte qu'une réponse qui en définit une et mène à un autre nœud y affiche la nouvelle valeur.

Un client avec le mod affiche un dialogue comme un panneau près du bas de l'écran, avec une ligne par réponse. Une ligne se choisit d'un clic ou en appuyant sur son numéro, de 1 à 8 ; Échap ou la touche d'inventaire ferme la conversation. Un client vanilla reçoit le même texte en lignes de chat, où chaque réponse est un `[n]` cliquable qui exécute `/rdplserver talk n`. Le serveur n'accepte un choix que tant que l'entité est vivante et à 8 blocs au plus du joueur, et ignore un numéro que le nœud actuel n'a pas ; l'écran se ferme tout seul quand le joueur s'éloigne de plus de 8 blocs. Un `start` absent, une réponse sans `text` et un `goto` inconnu sont consignés dans le journal et écartent le dialogue ou la réponse ; une variante d'entité dont le `dialog` n'est fourni par aucun pack est consignée et reste sans dialogue. Un panneau haut a une barre de défilement à droite et défile aussi avec la molette de la souris au-dessus du panneau.

## Dés et paquets

*modes de jeu*

`<namespace>/dice/*.json`

Le nom du fichier est à votre choix, et plusieurs fichiers s'additionnent. Un fichier nomme des dés dont les faces portent des poids, des paquets de cartes où l'on pioche sans remettre, qui entend un lancer par défaut, et la formulation des résultats. Les lancers se font avec [`/rdplserver game`](11-reference.md#jeux) et avec tout objet qui a [`rolls`](03-blocks-and-items-1.md#clés-de-fichier-dobjet).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "coin": "{player} tosses the old coin: {result}",
    "pickplayer": "{player} picks a player: {result}",
    "pickteam": "{player} picks a team: {result}",
    "heads": "heads",
    "tails": "tails",
    "lastnone": "No rolls yet",
    "nobody": "There is nobody to pick from",
    "notallowed": "You are not allowed to run that part of /rdplserver game",
    "usage": "/rdplserver game <coin|die|dice|deck|teamroll|tiebreak>",
    "die": "{player} rolls {dice}: {result}",
    "packdie": "{player} rolls {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} = {result}",
    "advantage": "{player} rolls {dice} with advantage: {first} and {second}, keeps {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first} and {second}, keeps {result}",
    "pickmember": "{player} picks from {team}: {result}",
    "draw": "{player} draws from {deck}: {result} ({left} left)",
    "reshuffled": "{deck} was empty, so it is reshuffled: {player} draws {result} ({left} left)",
    "shuffle": "{player} shuffles {deck}: {left} cards",
    "left": "{deck} has {left} card(s) left",
    "empty": "{deck} is empty, so shuffle it first",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "{result} wins the team roll with {score}",
    "tiebreak": "The tie in {objective} between {sides} goes to {result}",
    "notie": "{objective} has no tie at the top",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group}'s turn: {seconds} seconds",
    "turnclock": "{group}'s turn: {seconds}",
    "turnwarn": "{group}: {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes the turn",
    "turngap": "Next turn in {seconds}",
    "notturn": "It is not your turn",
    "noturns": "No turns are running",
    "badsides": "A die has 2 to 1000 sides, not {sides}",
    "badroll": "'{roll}' is not a roll such as 2d6+1, with 1 to 100 dice of 2 to 1000 sides",
    "badaudience": "'{audience}' is not self, team, all, radius <blocks> or silent",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}"
  }
}
```

Les valeurs `runs` par carte d'un paquet acceptent la forme objet, de sorte que la fonction d'une carte peut porter ses propres membres de script à côté de `runs`. La fonction s'exécute d'abord, puis le script. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Clé du paquet | Type                      | Défaut | Ce qu'elle fait                                                                                                                                       |
| ------------- | ------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`        | objet de texte vers texte | vide   | Texte de carte vers la fonction exécutée quand la carte est tirée, après le butin. Le joueur qui tire est celui en tant que qui la fonction s'exécute |
| `loot`        | objet de texte vers texte | vide   | Texte de carte vers la table de butin versée dans l'inventaire du joueur qui tire quand la carte est tirée, avant que la fonction ne s'exécute        |

Une carte `roll` peut faire correspondre une carte tirée avec `drew`, et un script peut écouter chaque lancer avec `dice_roll`.

| Clé        | Type  | Défaut | Rôle                                                                                                                                                                                                                                                                           |
| ---------- | ----- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `audience` | texte | `all`  | Qui entend un lancer qui ne nomme pas le sien : `self`, `team`, `all`, `radius <blocs>` ou `silent`. Le premier pack qui la définit l'emporte ; un suivant est consigné                                                                                                        |
| `dice`     | objet | vide   | Nom du dé vers un objet de face et de poids. Une face de poids 2 sort deux fois plus souvent qu'une de poids 1. Les poids sont des entiers à partir de 1                                                                                                                       |
| `decks`    | objet | vide   | Nom du paquet vers sa liste de cartes, ou vers un objet `{ "cards": [...], "reshuffle": false }`. `reshuffle` vaut `true` sauf indication : piocher dans un paquet vide remélange toutes les cartes puis pioche. Avec `false` le paquet reste vide jusqu'à `game deck shuffle` |
| `says`     | objet | vide   | Clé de formulation vers un texte, à la place de la formulation du mod dans toutes les langues. Les clés et leurs champs sont plus bas                                                                                                                                          |

Un nom de dé ou de paquet appartient au premier pack qui le charge. Un autre pack qui reprend ce nom, ou le nom `coin`, est écarté avec une erreur dans le journal. Un dé du pack se lance avec `game die <name>` et montre sa face ; enregistré comme score, il compte comme la place de la face dans le fichier, à partir de 1.

Un paquet est une pile qui s'épuise. `game deck draw <name>` pioche une carte au hasard dans ce qui reste, et rien ne revient avant que le paquet vide se remélange à la pioche suivante ou que `game deck shuffle <name>` remette toutes les cartes. La pile est enregistrée avec le monde, donc un redémarrage ne la mélange pas.

Chaque lancer utilise le hasard propre au monde et s'écrit dans le journal avec qui l'a fait, ce qui a été lancé et le résultat. `game last` montre les plus récents. Les résultats partent en lignes de chat ordinaires construites sur le serveur, donc un joueur sans le mod les lit aussi. La notation des dés se lit comme le nombre, `d`, les faces et un modificateur facultatif : `3d8-2` fait trois dés à huit faces additionnés, moins 2, et `d20` un dé à vingt faces. Le chat et le journal écrivent le lancer en toutes lettres, comme « Boss lance 3 dés à huit faces, moins 2 : [2, 6, 7] = 13 », et `{dice}` contient cette formulation.

Un objet peut enregistrer ce qu'il lance, et une carte peut répondre à un lancer. L'objet ci-dessous lance `2d6` quand on l'utilise, l'annonce à l'auditoire et écrit le total comme score de son porteur dans l'objectif `dice_total`. La carte s'affiche quand quelqu'un lance `2d6` et obtient 10 ou plus, et exécute une fonction qui peut lire ce score.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "maxSize": 16 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Un coup de chance",
  "lines": ["{player} a fait un beau lancer."],
  "runs": "mypack:lucky_throw"
}
```

`/rdplserver game` comme le lancer d'un objet déclenchent la carte, une fois le score enregistré. Un lancer depuis la console ou un bloc de commande n'a pas de joueur et ne déclenche aucune carte. Sans `rollStore` et `roll`, l'objet et la carte se comportent comme avant.

| Clé de formulation                                            | Champs                                                             |
| ------------------------------------------------------------- | ------------------------------------------------------------------ |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                             |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | aucun                                                              |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                        |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                    |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                        |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`            |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                   |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                         |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                     |
| `left`, `empty`, `nodeck`                                     | `{deck}`, et `{left}` pour `left`                                  |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                   |
| `teamrollwin`                                                 | `{result}`, `{score}`                                              |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                               |
| `notie`, `noobjective`                                        | `{objective}`                                                      |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                             |
| `turnout`, `turnpass`                                         | `{group}`                                                          |
| `turngap`                                                     | `{seconds}`                                                        |
| `notturn`, `noturns`                                          | aucun                                                              |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` dans l'ordre |

La formulation propre du mod se trouve dans ses fichiers de langue sous `rdpl.game.<key>`, donc un pack de ressources peut aussi la changer langue par langue.

## Jeux de plateau

*modes de jeu*

`<namespace>/games/*.json`

Un fichier est un jeu de plateau, nommé d'après son nom de fichier. Il fixe le plateau, les deux camps, les pièces et leur façon de se déplacer, la position de départ et ce que rapporte un résultat. `game board start <game> <board>` installe un plateau là où se tient l'expéditeur, ou à la position donnée : les cases sont posées un bloc plus bas, les colonnes vont vers l'est et les rangées vers le sud, et chaque pièce est une créature au choix du pack, immobile, muette et invulnérable, et nommée d'après son camp. Une pièce prise se tient à côté du plateau.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snow_golem", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:iron_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evoker", "minecraft:vindicator"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3 },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "quiet": false,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1 }
}
```

Les clés de résultat `wins`, `loses` et `draws` acceptent la forme objet, avec `runs` et les membres de script à côté. La fonction s'exécute d'abord, puis le script. Les membres de script sont détaillés sous [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Clé                  | Type          | Défaut            | Rôle                                                                                                                                                                                                                                                             |
| -------------------- | ------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`               | texte         | le nom du fichier | Le nom affiché dans le chat et dans le résultat                                                                                                                                                                                                                  |
| `board`              | objet         | 8 sur 8           | `files` et `ranks`, de 2 à 16 chacun, et les états de bloc `light` et `dark` posés sous les cases. S'ils manquent, le sol reste tel quel                                                                                                                         |
| `sides`              | liste         | `White`, `Black`  | Deux objets de `name` et `color`, une couleur de chat. Le premier camp joue en premier et se place avec les lettres majuscules                                                                                                                                   |
| `pieces`             | objet         | aucun             | Nom de pièce vers un objet des clés de pièce ci-dessous                                                                                                                                                                                                          |
| `setup`              | liste         | aucun             | Un texte par rangée, la rangée 1 d'abord. La lettre d'une pièce la place, en majuscule pour le premier camp et en minuscule pour le second, et `.` laisse la case vide                                                                                           |
| `rules`              | objet         | aucun             | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw` et `respectsClaims`, ci-dessous                                                                                                                                                                        |
| `clock`              | objet         | aucun             | `minutes` pour chaque camp et `addSeconds` ajoutées après chaque coup. Le camp dont le temps s'écoule perd                                                                                                                                                       |
| `ai`                 | nombre        | `2`               | Le niveau de l'ordinateur, de 1 à 4, pour un camp que personne ne tient                                                                                                                                                                                          |
| `result`             | objet         | aucun             | L'`objective` payé à la fin de la partie, avec les points `win`, `draw` et `loss`, 1, 0 et 0 s'ils manquent                                                                                                                                                      |
| `result.paysSelf`    | true ou false | `true`            | `true` : un joueur qui tient les deux camps est payé pour les deux. `false` : rien n'est payé quand un seul joueur tient les deux camps                                                                                                                          |
| `result.paysClosed`  | true ou false | `true`            | `true` : les points sont payés pendant que le score est fermé, comme pendant une attente de lobby. `false` : rien n'est payé pendant que le score est fermé. Les points ne sont jamais payés dans une manche déjà terminée                                       |
| `result.paysMembers` | true ou false | `false`           | `true` : les points vont à chaque membre en ligne de l'équipe du détenteur, selon ce que disent `individuals` et `teamTotals` de l'objectif. `false` : la ligne propre du détenteur est payée                                                                    |
| `result.draws`       | texte         | aucun             | Une fonction exécutée pour chaque joueur en ligne qui tient l'un des deux camps, quand une partie se termine par une égalité. Même règle pour un joueur qui tient les deux camps                                                                                 |
| `result.loot`        | texte         | aucun             | Une table de butin tirée pour chaque joueur en ligne qui tient le camp gagnant, les piles allant dans l'inventaire du joueur. Rien n'est tiré pour une égalité                                                                                                   |
| `seat`               | objet         | aucun             | Une condition `when`, comme dans une carte, que le joueur doit remplir pour prendre une place libre. Un joueur qui ne la remplit pas est refusé par une ligne de chat et ne prend pas la place. Une place déjà tenue n'est plus vérifiée                         |
| `quiet`              | vrai ou faux  | `false`           | `true` : retire du chat les lignes de coups, de pièce choisie et d'échec. Les refus et le résultat sont toujours envoyés, et chaque coup reste consigné dans `logs/rdpl.log`. `false` : les lignes de coups, de pièce choisie et d'échec vont aussi dans le chat |

| Clé de pièce | Type         | Rôle                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `letter`     | texte        | La lettre utilisée dans `setup` et dans `game board show`                                                                                                                                                                                                                                                                                                                |
| `value`      | nombre       | Sa valeur pour l'ordinateur                                                                                                                                                                                                                                                                                                                                              |
| `mobs`       | liste        | La créature de chaque camp, le premier camp d'abord. `mob` en donne une pour les deux                                                                                                                                                                                                                                                                                    |
| `moves`      | liste        | Des pas sous forme d'objets : `steps`, une liste de décalages `[file, rank]` vus depuis le bord du camp ; `slides`, pour continuer jusqu'à être bloqué ; `captures`, `both` (par défaut), `never`, `only` ou `hop`, qui saute une pièce de l'autre camp vers la case vide derrière elle et la prend ; et `firstRange`, combien de pas elle peut faire à son premier coup |
| `royal`      | vrai ou faux | `true` : le camp perd quand cette pièce est mise en échec et mat, et aucun coup ne peut la laisser attaquée. Sans pièce royale, un camp qui n'a plus de coup perd. `false` : l'échec et mat ne termine pas la partie pour cette pièce                                                                                                                                    |
| `enPassant`  | vrai ou faux | `true` : peut prendre une pièce qui vient de passer deux cases à côté d'elle. `false` : ne peut pas prendre en passant                                                                                                                                                                                                                                                   |
| `castles`    | texte        | Une pièce partenaire : cette pièce avance de deux cases vers un partenaire qui n'a pas bougé, qui saute par-dessus elle                                                                                                                                                                                                                                                  |
| `promotes`   | liste        | Ce qu'elle peut devenir sur la dernière rangée. La première est prise sauf si le coup en nomme une autre                                                                                                                                                                                                                                                                 |

| Règle            | Rôle                                                                                                                                                                                                                                                                                                                       |
| ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Un camp qui peut prendre doit prendre                                                                                                                                                                                                                                                                                      |
| `chainCaptures`  | Après un saut qui prend, la même pièce continue de prendre tant qu'elle le peut                                                                                                                                                                                                                                            |
| `quietDraw`      | Combien de coups d'affilée, les deux camps comptés, peuvent passer sans prise ni coup d'une pièce qui peut être promue avant que la partie soit nulle. 0 ne donne jamais nulle                                                                                                                                             |
| `repeatDraw`     | La partie est nulle quand la même position, avec le même camp au trait, revient ce nombre de fois ; 3 est la triple répétition des échecs. Seules comptent les positions depuis la dernière prise ou le dernier coup d'une pièce qui peut être promue. 0 ne donne jamais nulle                                             |
| `respectsClaims` | `true` : un joueur a besoin de la permission du claim sur la case (le bloc de la case pour un clic sur la case ou sur une pièce, la case de départ pour `game board move`) pour choisir, déplacer ou prendre une place ; un joueur refusé reçoit une ligne de chat. `false` (par défaut) : les claims ne sont pas vérifiés |
| `fakePlayers`    | `false` : un faux joueur, comme une machine ou un déployeur, est refusé à chaque clic et déplacement. `true` (par défaut) : il joue comme tout le monde                                                                                                                                                                    |
| `reach`          | Nombre de blocs depuis la position de départ du plateau où un joueur peut se trouver, dans la dimension du plateau, pour cliquer sur une pièce ou une case ou utiliser `game board move`. 0 (par défaut) ne fixe aucune limite                                                                                             |

Un camp appartient au premier joueur qui fait un clic droit sur l'une de ses pièces, ou à son équipe du tableau des scores s'il en a une, si bien que tout membre peut ensuite le jouer. Un camp que personne ne tient est joué par l'ordinateur dès que l'autre camp est pris, ou tout de suite quand `game board ai` lui fixe un niveau ; l'ordinateur réfléchit hors du fil du serveur, et son coup est joué sur celui-ci. Un clic droit sur une pièce montre où elle peut aller, puis un clic droit sur une case ou sur une pièce de l'autre camp l'y amène. `game board move` fait de même avec des noms de case, comme `e2 e4`, avec un nom de pièce à la fin pour une promotion. Quand un coup mène à une promotion et que `promotes` nomme plus d'une pièce, le joueur choisit parmi des options cliquables dans le chat ; sans choix dans les 10 secondes, ou s'il clique plutôt sur le plateau, la première est jouée. L'ordinateur choisit celle qu'il juge la meilleure. Une pièce qui prend frappe d'abord la pièce prise, avec un geste de frappe, un flash rouge de blessure et un bruit d'impact mais sans dégâts, puis la pièce prise rejoint sa rangée à côté du plateau.

`game board resign` abandonne la partie. `game board draw` propose la nulle, que l'autre camp accepte avec la même commande ; l'ordinateur refuse quand il est mieux placé. `game board takeback` demande d'annuler le dernier coup du demandeur, et l'autre camp accepte avec la même commande ; contre l'ordinateur, il est annulé tout de suite.

Un plateau est gardé dans les données sauvegardées du monde sous la forme de sa liste de coups. Quand le monde se charge ou que le pack est rechargé, la position est rejouée depuis cette liste, les pièces sont remises en place pour lui correspondre et toute pièce plus ancienne du plateau est retirée.

À la fin, `result` paie le détenteur de chaque camp dans son objectif, comme ligne de joueur ou d'équipe. Le résultat va aux joueurs près du plateau et à ceux qui tiennent un camp, sous forme de carte `rdpl:board_result` quand un fichier de cartes fixe cet id, et sinon sous forme de ligne de chat. La formulation se trouve dans les fichiers de langue du mod sous `rdpl.game.board.<key>`.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](07-generating-the-world.md) · [Suivant →](09-control-1.md)
