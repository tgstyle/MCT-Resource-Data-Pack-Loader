[Sommaire](../../HOWTO.md#français) · [← Précédent](08-game-modes.md) · [Suivant →](09-control-2.md)

# Contrôle

## Scripts

Un script s'exécute lorsqu'un JSON du pack le nomme, avec `scriptFile` (un fichier `.js` du pack) ou `script` (du JavaScript écrit directement dans le JSON). Un fichier `.js` qu'aucun JSON ne nomme ne s'exécute jamais. Les scripts sont du JavaScript de niveau ES6 environ. RDPL les exécute avec le moteur Rhino intégré au mod, sous forme de code interprété. Les sections ci-dessous commencent par un exemple de script qui fonctionne, puis donnent la référence : les événements, l'objet `rdpl`, les valeurs que reçoit un script, le JavaScript qui fonctionne et l'endroit où vont les erreurs.

### Activer les scripts

Un pack qui contient un fichier `scripts/events/*.json` avec une entrée valide exécute ses scripts dès son chargement, et `/rdplserver reload` les charge à nouveau. Aucun fichier de configuration du jeu ne désactive les scripts d'événement, les scripts d'objet ni `rdpl`, et le journal ne contient aucune ligne indiquant qu'un script a été ignoré parce que les scripts sont désactivés.

Les scripts de registre font exception. Ils s'exécutent pendant le chargement du jeu, ils ont donc besoin que la catégorie `content` ait `load` activé (la valeur par défaut) et `vanillaClients` désactivé (la valeur par défaut). Si l'un des deux est modifié, les scripts de registre ne s'exécutent jamais, et aucune ligne ne le signale. Avec `load` activé et `vanillaClients` désactivé, une entrée dont aucun mod ne fournit le registre est écrite dans le journal sous la forme `no mod provides the registry '<name>', ignoring it`.

Un script installé qui ne fait rien n'est donc jamais désactivé : vérifiez plutôt le JSON du pack et le journal (voir [Où vont les erreurs](#où-vont-les-erreurs)).

### Votre premier script

Ce pack indique ce que contenait un coffre. Quand un joueur casse un coffre, la barre d'action indique combien de lingots d'or il contenait. Le pack est un zip dans `rdploader/`, avec cette disposition :

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` est le fichier habituel :

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` nomme l'événement, filtre les coffres et pointe vers le fichier du script :

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js` :

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Le script reçoit `pos` (la position du bloc cassé) et `rdpl` parce que `block_break` les fournit, comme l'indique le tableau des types d'événements. `rdpl.world.scanAt` compte les lingots d'or dans le conteneur à cette position, et `rdpl.actionbar` affiche le texte au joueur qui a cassé le bloc.

Pour l'essayer :

1. Placez le zip dans `rdploader/`, puis lancez un monde, ou exécutez `/rdplserver reload` dans un monde déjà lancé.
2. Posez un coffre, mettez-y quelques lingots d'or, puis cassez-le.
3. La barre d'action affiche `Chest held 3 gold ingots, item handler: true`, avec votre compte.

Si rien ne se passe, ouvrez `logs/rdpl.log` dans le dossier du jeu. Une entrée contenant une faute de frappe dans une clé, un événement inconnu, ou un `scriptFile` qui ne commence pas par `scripts/` et ne se termine pas par `.js` y est consignée avec le nom du fichier, et l'entrée est ignorée. Un script qui échoue est consigné sous la forme `Script shrine:scripts/chest_broken.js failed: ...`, avec le numéro de ligne.

### D'autres exemples

Tous ces exemples se trouvent dans le pack RDPLExampleScripts, sous `assets/shrine/`, sauf les deux derniers.

Un `script` en ligne garde un court script dans le JSON, sans fichier `.js`. La dernière valeur du script décide : si elle est le texte `'cancel'`, elle annule l'événement. Cette entrée refuse un coup sur un mouton quand le joueur tient un bâton, et met le bâton en recharge pendant deux secondes :

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Les données sauvegardées avec `rdpl.data()` permettent à un script de se souvenir d'une exécution à l'autre, car chaque exécution repart avec des variables neuves. `scripts/login.js`, lancé par une entrée `player_login`, compte les visites d'un joueur :

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` est l'autre endroit où garder quelque chose entre deux exécutions, et le seul où les scripts se partagent des données. Il renvoie une seule table pour tout le serveur, que chaque script lit et écrit avec `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` et `keys()`. Contrairement à `rdpl.data()`, elle garde n'importe quelle valeur telle quelle, une fonction comprise, si bien qu'un script peut stocker une fonction d'aide et qu'un autre l'appelle. Elle n'est jamais sauvegardée : `/rdplserver reload` et l'arrêt du serveur la vident, donc un script qui trouve une clé absente la remet.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Un pack qui veut seulement remettre des objets à un joueur à sa connexion n'a besoin d'aucune entrée d'événement. Un fichier dans `starting_items/` donne ses objets à la connexion d'un joueur :

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Clé     | Type    | Défaut | Signification                                                                                                                                              |
| ------- | ------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items` | liste   | aucun  | Les piles à donner. Chaque entrée a un `item` (comme `minecraft:bread`, avec une meta ou un NBT comme ailleurs) et un `count` d'au moins 1, `1` par défaut |
| `once`  | booléen | `true` | `true` : chaque joueur reçoit les objets à la première connexion après l'apparition du fichier, et jamais plus. `false` : chaque connexion les donne       |

Le drapeau `once` est conservé par joueur, sous le nom du pack et du fichier, donc un fichier ajouté plus tard donne ses objets aux joueurs déjà venus. Ce qui ne tient pas dans l'inventaire tombe aux pieds du joueur. Une entrée sans objet, ou avec un objet inconnu, est signalée dans le journal avec le nom du fichier et l'entrée, puis ignorée.

`rdpl.schedule` exécute une fonction plus tard. `scripts/altar_placed.js` s'exécute quand un joueur pose un bloc d'or dans la Surface ; il lit et écrit les données du monde, celles du joueur et celles d'une équipe, fait apparaître un mouton, et affiche un second message dans la barre d'action cinq secondes plus tard :

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Un script `loot_drop` modifie ce qu'un mob laisse tomber grâce à `drops`. Celui-ci retire la chair putréfiée des objets d'un zombie et ajoute une émeraude :

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

La boucle compte à rebours, pour que retirer une pile ne décale pas celles qui restent à vérifier.

Un script `loot_roll` agit sur le résultat de n'importe quelle table de butin, et pas seulement sur celui d'un mob. Celui-ci ajoute une émeraude à chaque tirage de la table de coffre d'un pack :

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Un script de registre ajoute un objet pendant le chargement du jeu. Son entrée se trouve dans `scripts/registries/`, et non dans `scripts/events/` :

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

Le nom doit être dans l'espace de noms du pack, ici `shrine`. L'objet a toujours besoin d'un modèle, d'une texture et d'une entrée de lang pour s'afficher correctement en jeu.

### Quel JavaScript fonctionne

Le moteur est Rhino, réglé sur le niveau de langage ES6 et exécuté en mode interprété. Ces éléments fonctionnent :

- `var`, `let` et `const`, avec `let` et `const` limités à leur bloc
- fonctions fléchées, paramètres par défaut, et la syntaxe spread et rest `...`
- littéraux de gabarit, comme `` `Visit ${visits}` ``
- déstructuration des tableaux et des objets, dans les déclarations comme dans les paramètres
- `for...of`, générateurs avec `function*`, et `Symbol`
- `Map`, `Set`, `WeakMap` et `WeakSet`
- `JSON.parse` et `JSON.stringify`, et `Math`, y compris l'opérateur `**`
- `??`, `??=` et `?.`
- méthodes de chaînes comme `includes`, `startsWith`, `repeat` et `at`, méthodes de tableaux comme `includes`, `at` et `flatMap`, et `Object.assign` et `Object.fromEntries`

Ces éléments ne fonctionnent pas :

- `class`. C'est un mot réservé que l'analyseur rejette, donc un script qui l'utilise ne se compile pas. Utilisez à la place une fonction et un objet.
- `async` et `await`, ainsi que `import` et `export`.
- `Packages` dans n'importe quel script. Utilisez `java(className)` à la place (voir [Ce qu'un script peut atteindre](#ce-quun-script-peut-atteindre)).
- Les noms de navigateur et de Node comme `console`, `setTimeout` et `require`. Un script ne les reçoit pas. Utilisez `rdpl.schedule` pour attendre, et le journal pour signaler.

Chaque exécution commence avec un jeu de variables neuf : un `var` défini dans une exécution disparaît à la suivante. Gardez ce qui doit survivre dans `rdpl.data()`. Une exécution s'arrête après 50 ms (voir [Limites](#limites)), et une pile d'appels de plus de 200 niveaux échoue.

### Les valeurs que reçoit un script

Chaque événement remet à un script ses propres valeurs (voir le tableau des types d'événements). Ce sont les objets du jeu eux-mêmes ; un script appelle donc les noms de méthodes MCP 1.12.2, comme `pos.getX()` et `player.getName()`. RDPL associe les noms lisibles aux membres obfusqués du jeu. Une méthode que le tableau ci-dessous ne liste pas est utilisable dès qu'elle a un nom MCP lisible. Une méthode qui prend en argument un type du jeu, comme un `DamageSource`, ne peut pas être appelée depuis un script d'événement, car un script ne peut pas en construire un.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (une position de bloc) :

| Membre                                   | Ce qu'il donne                                  |
| ---------------------------------------- | ----------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Les coordonnées, sous forme de nombres          |
| `up()`, `down()`                         | La position du bloc au-dessus ou en dessous     |
| `north()`, `south()`, `east()`, `west()` | La position du bloc voisin dans cette direction |
| `add(x, y, z)`                           | La position déplacée de ce décalage             |

`state` (un état de bloc) :

| Membre                         | Ce qu'il donne                                      |
| ------------------------------ | --------------------------------------------------- |
| `getBlock()`                   | Le bloc                                             |
| `getBlock().getRegistryName()` | L'identifiant du bloc, comme `minecraft:gold_block` |
| `getMaterial()`                | Le matériau du bloc                                 |
| `isFullCube()`                 | Vrai pour un cube plein                             |

`entity` et `player` (un joueur est une entité avec davantage) :

| Membre                                       | Ce qu'il donne                                                   |
| -------------------------------------------- | ---------------------------------------------------------------- |
| `getName()`                                  | Le nom ; celui du joueur, ou celui du mob                        |
| `getEntityId()`, `getUniqueID()`             | L'identifiant numérique, et l'UUID (appelez `toString()` dessus) |
| `getPosition()`                              | La position de bloc dans laquelle il se trouve                   |
| `posX`, `posY`, `posZ`                       | Sa position exacte, sous forme de champs                         |
| `isDead`                                     | Vrai quand il a été retiré                                       |
| `isBurning()`, `isSneaking()`, `isInWater()` | Vrai quand il brûle, s'accroupit ou se trouve dans l'eau         |
| `getHealth()`, `getMaxHealth()`              | La santé d'une entité vivante, d'un mob ou d'un joueur           |
| `setHealth(value)`                           | Définit la santé d'une entité vivante                            |
| `getHeldItemMainhand()`                      | La pile dans sa main principale                                  |
| `getEntityWorld()`                           | Le monde dans lequel il se trouve                                |
| `getDisplayName()` (joueur)                  | Le nom tel qu'il apparaît dans le chat                           |
| `getFoodStats().getFoodLevel()` (joueur)     | La valeur de faim du joueur                                      |
| `isCreative()` (joueur)                      | Vrai en mode créatif                                             |
| `addExperienceLevel(n)` (joueur)             | Donne au joueur n niveaux d'expérience                           |
| `getTags()` (joueur)                         | Les tags du joueur, y compris ceux que `addStage` définit        |

Une pile d'objets, comme `player.getHeldItemMainhand()` ou `drops.stack(0)` : `getCount()` donne le nombre, `isEmpty()` est vrai pour l'absence d'objet, `getItem().getRegistryName()` donne l'identifiant de l'objet, et `getDisplayName()` son nom.

Valeurs simples :

| Nom          | Dans les événements                                   | Ce que c'est                                                                                                                                                                         |
| ------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `attacker`   | `entity_hurt`, `loot_drop`                            | L'entité qui a infligé les dégâts, ou `null` pour une chute, un feu et autres dégâts semblables. Vérifiez la présence de `null` avant de l'utiliser                                  |
| `damageType` | `entity_hurt`, `loot_drop`                            | Texte, comme `player`, `mob`, `fall`, `lava` ou `drown`                                                                                                                              |
| `amount`     | `entity_hurt`                                         | Les dégâts, sous forme de nombre                                                                                                                                                     |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Numéros de dimension : `0` pour la Surface, `-1` pour le Nether, `1` pour l'End. Pour `portway_travel`, ce sont les identifiants des blocs portway, et `from` est vide pour un objet |
| `from`, `to` | `entity_phase`                                        | Numéros de phase : `0` pour la base et `1` pour la première phase                                                                                                                    |
| `tick`       | `server_tick`, `entity_tick`                          | L'heure du monde : celle de la Surface pour `server_tick`                                                                                                                            |
| `event`      | `mod_event`                                           | L'objet événement de la classe nommée dans `class` ; ses méthodes lisibles fonctionnent                                                                                              |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | La liste des objets lâchés, voir sous le tableau des types d'événements                                                                                                              |
| `hurt`       | `entity_hurt`                                         | L'objet de dégâts, voir sous le tableau des types d'événements                                                                                                                       |
| `swept`      | `map_reset`                                           | Le nombre d'entités retirées par la réinitialisation                                                                                                                                 |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | La clé de la porte                                                                                                                                                                   |
| `portal`     | `portal_lit`, `portal_travel`                         | L'identifiant du bloc de portail                                                                                                                                                     |
| `portway`    | `portway_activate`, `portway_travel`                  | L'identifiant de bloc du portway                                                                                                                                                     |
| `network`    | `portway_activate`, `portway_travel`                  | Le réseau du portway                                                                                                                                                                 |
| `container`  | `container_open`                                      | L'identifiant de bloc du conteneur                                                                                                                                                   |
| `board`      | `board_move`, `board_end`                             | Le nom du plateau, tel que défini par `game board start`                                                                                                                             |
| `game`       | `board_move`, `board_end`                             | Le nom de fichier du jeu, comme `chess`                                                                                                                                              |
| `side`       | `board_move`                                          | Le nom du camp qui a joué                                                                                                                                                            |
| `piece`      | `board_move`                                          | Le nom de la pièce qui a bougé                                                                                                                                                       |
| `winner`     | `board_end`                                           | Le nom du camp gagnant, ou `draw`                                                                                                                                                    |
| `reason`     | `board_end`                                           | Comment la partie s'est terminée, comme `checkmate`, `resign` ou `time`                                                                                                              |
| `table`      | `loot_roll`                                           | L'identifiant de la table de butin tirée, comme `minecraft:chests/simple_dungeon`                                                                                                    |
| `targetType` | `loot_roll`                                           | À quoi sert la table : `chest`, `block`, `entity`, `fishing` ou `other`, d'après le début de son chemin                                                                              |
| `card`       | `card_show`                                           | La clé de règle de la carte                                                                                                                                                          |
| `dimension`  | `entity_tick`                                         | Le numéro de la dimension où se trouve l'entité, `0` pour la Surface                                                                                                                 |
| `shooter`    | `projectile_hit`                                      | L'entité qui a tiré le projectile, ou `null` quand il n'en a pas                                                                                                                     |
| `target`     | `projectile_hit`                                      | L'entité que le projectile a touchée, ou `null` quand il a touché un bloc                                                                                                            |
| `hit`        | `projectile_hit`                                      | `"entity"` ou `"block"`, ce que le projectile a touché                                                                                                                               |
| `facing`     | `block_interact`, scripts d'objet                     | La face sous forme de texte : `down`, `up`, `north`, `south`, `west` ou `east`                                                                                                       |

`rdpl.level` est le monde du serveur. `rdpl.level.getBlockState(pos)` donne un état de bloc, `rdpl.level.getTotalWorldTime()` donne l'heure du monde, et `rdpl.level.getMoonPhase()` donne la phase de lune de 0 à 7, `0` pour la pleine lune et `4` pour la nouvelle lune, les mêmes nombres que ceux qu'utilise `moonPhases` dans les conditions d'apparition.

### Où vont les erreurs

Chaque message de script va dans `logs/rdpl.log`, dans le dossier du jeu. Un script qui échoue ne fait jamais planter le jeu et n'arrête pas les autres scripts. Les noms dans les lignes sont de la forme `<namespace>:<path>` pour un fichier, comme `shrine:scripts/chest_broken.js`, et `<entry file id>#<number>` pour un script en ligne.

| Cas                                                   | Ligne de journal                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Fichier nommé mais absent                             | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Erreur de compilation (une faute de frappe, `class`)  | `Script <name> did not compile: <message>`, et le script est ignoré jusqu'au prochain rechargement                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Erreur d'exécution                                    | `Script <name> failed: <message>`, puis la pile du script avec les numéros de ligne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Au-delà de la limite de temps                         | `Script <name> took longer than 50 ms, stopped`, avec 50 ms sauf si `timeLimitMs` indique autre chose                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Désactivé                                             | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, écrit quand un script échoue ou dépasse la limite de temps trois fois de suite. Une exécution réussie remet le compte à zéro. `<side>` vaut `server` ou `client`. Côté serveur, le réglage `disableOnError` indique quels types font cela : vide signifie tous les types sauf `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` et `player_login`. Un script client le fait toujours, et se contente d'être consigné |
| Classe Java introuvable                               | `Script <name> failed: The class <name> was not found`, quand `java(className)` nomme une classe qui n'existe pas                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Classe inutilisable de ce côté                        | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quand la classe nomme une autre classe qu'un serveur dédié n'a pas, comme du code côté client seulement                                                                                                                                                                                                                                                                                                                                                              |
| Pas une interface                                     | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quand `rdpl.implement` nomme une classe qui n'est pas une interface                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Interface introuvable                                 | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quand `rdpl.implement` nomme une classe qui n'existe pas                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Méthode implémentée sans fonction                     | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quand un appel atteint une méthode absente de la table et que l'interface n'a pas de valeur par défaut pour elle                                                                                                                                                                                                                                                                                                                                         |
| Méthode implémentée hors du thread serveur            | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, et l'appel renvoie la valeur zéro                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Méthode implémentée renvoyant le mauvais type         | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, et l'appel renvoie la valeur zéro                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Une fonction planifiée échoue                         | `Script scheduled function of <name> took longer than 50 ms, stopped`, ou `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Trop de fonctions planifiées                          | `Script scheduler: too many scheduled script functions, dropped`, consigné une seule fois. Ensuite `rdpl.schedule` écarte les fonctions suivantes sans ligne de journal, jusqu'à ce que la file se vide                                                                                                                                                                                                                                                                                                                                                                         |
| Un script a trop de fonctions planifiées              | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, consigné une fois par script jusqu'à ce que la file se vide. `N` est `maxScheduledPerScript`, et les suivantes sont écartées sans ligne de journal                                                                                                                                                                                                                                                                                                                                                 |
| Dépassement du budget de tick                         | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, consigné une fois par tick. `N` est `tickBudgetMs`. Une exécution de script qui commencerait après est sautée jusqu'au tick suivant, et les fonctions planifiées échues attendent dans la file                                                                                                                                                                                                                                                                                                  |
| Au-delà de `errorLogLimit`                            | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, une fois par script, à la première erreur après `N`. `N` est `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                      |
| Un script `when` échoue ou dépasse la limite de temps | `Entry <id> is held back: its when script <name> failed` pour les règles de recette, ou `The when script <name> failed, so the entry it gates is held back` pour les cartes, zones et événements. L'entrée est ignorée et le reste du pack s'exécute                                                                                                                                                                                                                                                                                                                            |
| L'entrée ne se charge pas                             | `<file id>: <reason>, ignoring it`, avec les raisons listées sous les tableaux des événements et des registres                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

Un script qui n'a pas pu se compiler reste en échec jusqu'à `/rdplserver reload` ; corrigez le fichier, puis rechargez. `Packages` dans un script n'est pas un refus : le nom n'existe tout simplement pas, et le journal indique `Script <name> failed:` avec une erreur de référence à ce sujet.

### Événements de script

`<namespace>/scripts/events/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier est une entrée : l'événement à écouter, un filtre facultatif, et le script à exécuter quand l'événement se produit.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Clé          | Requis                | Valeur              | Défaut                                         | Rôle                                                                                                                                                                                                                                                                                                                     |
| ------------ | --------------------- | ------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | non                   | liste de chaînes    | aucun                                          | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                 |
| `event`      | oui                   | un type d'événement | aucun                                          | L'événement à écouter, dans le tableau ci-dessous                                                                                                                                                                                                                                                                        |
| `every`      | non                   | entier, ticks       | `1` ; `20` pour `player_tick` et `server_tick` | Ne s'exécute que sur les ticks où l'heure du monde est un multiple de cette valeur. Vérifié avant que le script ne s'exécute. En dessous de 1, c'est signalé et l'entrée est ignorée                                                                                                                                     |
| `filter`     | non                   | objet               | tous                                           | Restreint l'événement aux cas qui correspondent. Vérifié avant que le script ne s'exécute, voir les clés de filtre ci-dessous                                                                                                                                                                                            |
| `script`     | non                   | texte               | aucun                                          | JavaScript en ligne à exécuter                                                                                                                                                                                                                                                                                           |
| `scriptFile` | non                   | chemin              | aucun                                          | Un chemin sous `scripts/` dans le même namespace, se terminant par `.js`                                                                                                                                                                                                                                                 |
| `class`      | `mod_event` seulement | texte               | aucun                                          | Le nom complet de la classe d'événement qu'écoute une entrée `mod_event`. Voir plus bas                                                                                                                                                                                                                                  |
| `bus`        | `mod_event` seulement | texte               | `forge`                                        | Le bus d'événements sur lequel la classe est postée : `forge`, `terrain_gen` ou `ore_gen`. Voir plus bas                                                                                                                                                                                                                 |
| `subclasses` | `mod_event` seulement | booléen             | `false`                                        | `true` lance aussi l'entrée pour chaque classe d'événement qui hérite de `class`                                                                                                                                                                                                                                         |
| `hook`       | `mod_event` seulement | objet               | aucun                                          | Écoute par une méthode d'un autre mod au lieu d'un événement Forge. Prend la place de `class` ; voir Crochets hors du bus du chargeur ci-dessous                                                                                                                                                                         |
| `when`       | non                   | objet               | aucun                                          | Les mêmes conditions que dans les autres fichiers, comme le `when` d'une discussion : `advancement`, `dimension`, `scoreAtLeast` avec `objective`, `team`, `data`, `gate` et le reste. Vérifié pour le joueur de l'événement ; un événement sans joueur ne passe jamais un `when`                                        |
| `runs`       | non                   | texte               | aucun                                          | Lancé pour le joueur : `mypack:name` lance une fonction, `card:<id>` affiche une carte, `dialog:<id>` ouvre une discussion, `command:<line>` lance une commande, y compris une commande du pack. Sans joueur, une fonction se lance à la position de l'événement ; une carte ou une discussion est refusée au chargement |
| `cancel`     | non                   | booléen             | `false`                                        | Arrête l'événement là où il peut l'être. Indiqué pour chaque événement ci-dessous ; sur un événement qui ne peut pas être arrêté, c'est consigné et ignoré                                                                                                                                                               |
| `deny`       | non                   | texte               | aucun                                          | Affiché au joueur quand `when` échoue, comme une ligne de la barre de messages, ou une carte comme `card:<id>`. Affiché au plus une fois toutes les deux secondes par entrée                                                                                                                                             |

Une entrée qui a à la fois `script` et `scriptFile` est ignorée et consignée comme erreur. Une entrée doit avoir au moins un de `runs`, `cancel` et un script, sinon elle est ignorée et consignée. Quand `when` échoue, `runs`, `cancel` et le script sont tous ignorés. Un script `when` qui échoue, dépasse sa limite de temps ou ne compile pas compte comme faux, si bien que l'entrée est ignorée de la même façon et que le journal le nomme.

Une entrée `detector_change`, dans `assets/<namespace>/scripts/events/` :

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Clés de filtre :

| Clé           | Valeur                                      | Correspond à                                                                                                                                         |
| ------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimension, ou une liste               | La dimension où se produit l'événement                                                                                                               |
| `block`       | id de bloc, ou une forme `#`                | Le bloc posé ou cassé                                                                                                                                |
| `detector`    | nom de détecteur, ou une liste              | Le nom `detector` du bloc qui a changé                                                                                                               |
| `entity`      | id d'entité                                 | L'entité concernée par l'événement                                                                                                                   |
| `item`        | id d'objet, ou une forme `#`                | L'objet dans la main principale du joueur, de l'attaquant ou du poseur, voir plus bas                                                                |
| `biomes`      | nom de biome, ou une liste de noms          | Le biome à la position de l'événement, nommé comme dans `biomes` d'une règle de carte                                                                |
| `raid`        | identifiant de raid, ou une liste           | Le raid concerné par l'événement, pour `raid_start`, `raid_wave` et `raid_end`. Un nom sans espace de noms prend l'espace de noms du fichier de pack |
| `caveRegions` | clé de région de grotte, ou une liste       | La région de grotte à la position de l'événement. Une clé sans espace de noms prend l'espace de noms du fichier de pack                              |
| `game`        | nom du fichier de jeu, ou une liste de noms | La partie de jeu concernée par l'événement, pour `board_move` et `board_end`, nommée comme le fichier de jeu, comme `chess`                          |
| `command`     | nom de commande                             | Le nom de la commande, pour `command_run`                                                                                                            |
| `advancement` | identifiant de progrès                      | L'identifiant du progrès, pour `advancement`                                                                                                         |
| `button`      | `left` ou `right`                           | Le bouton de la souris, pour `block_click`                                                                                                           |
| `keybind`     | id de touche, comme `mypack:board`          | La touche pressée, pour `key_press`. Voir Fichiers de touches                                                                                        |
| `stage`       | nom d'étape, ou une liste                   | L'étape qui a changé, pour `stage_change`                                                                                                            |
| `change`      | `added` ou `removed`                        | Si l'étape a été ajoutée ou retirée, pour `stage_change`                                                                                             |

Un événement sans bloc ne correspond jamais à un filtre `block`, donc une entrée `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` avec une clé `block` ne s'exécute jamais.

Le filtre `item` vérifie ces mains :

- `entity_hurt` : la main principale de l'attaquant, qui peut être un mob.
- `block_break` et `player_login` : la main principale du joueur.
- `block_place` : la main avec laquelle le joueur a posé le bloc. Quand le poseur n'est pas un joueur, la main principale du poseur.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` et `trade` : la pile concernée par l'événement, celle utilisée, fabriquée, ramassée, lâchée ou reçue dans l'échange. `block_harvest` et `weight_tier` : la main principale du joueur.

Chaque type d'événement reçoit `pos`, `entity`, `player` et `item` en plus des valeurs ci-dessous, pour qu'un script n'ait jamais à savoir pour quel événement il s'exécute. `pos` est la position de l'événement (l'origine du monde pour `server_tick` et `map_reset`). `entity` est l'entité concernée par l'événement, ou `null`. `player` est cette entité quand c'est un joueur, sinon le joueur à l'origine de l'événement, comme l'attaquant ou le tueur, ou `null`. `item` est la pile que vérifie le filtre `item`, vide quand il n'y en a pas. Les valeurs ci-dessous sont celles qu'un événement ajoute ou nomme pour lui-même. Un `mod_event` reçoit les mêmes quatre valeurs de son événement.

Types d'événements :

| Événement            | Quand il se produit                                                                                                                                                                                                                                                                            | Valeurs que reçoit le script                                                                                                                                       | `"cancel"` fonctionne                     |
| -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------- |
| `block_place`        | Un bloc est posé                                                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `entity` (le poseur)                                                                                                                       | Oui                                       |
| `block_break`        | Un joueur casse un bloc                                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `player`                                                                                                                                   | Oui                                       |
| `entity_hurt`        | Toute entité vivante, joueurs compris, est sur le point de subir des dégâts. Ne se déclenche pas pour une entité invulnérable, déjà morte, ou résistante au feu contre les dégâts de feu                                                                                                       | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                               | Oui                                       |
| `entity_spawn`       | Un mob entre dans le monde pour la première fois (pas les joueurs)                                                                                                                                                                                                                             | `rdpl`, `entity`                                                                                                                                                   | Oui, et l'entité n'apparaît jamais        |
| `entity_despawn`     | Un mob disparaît, ou la suppression temporisée d'une variante d'entité y met fin                                                                                                                                                                                                               | `rdpl`, `entity`                                                                                                                                                   | Non                                       |
| `player_login`       | Un joueur rejoint                                                                                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_tick`        | Toutes les `every` ticks, pour chaque joueur, après le tick                                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                            | Non                                       |
| `server_tick`        | Toutes les `every` ticks, une fois, après le tick                                                                                                                                                                                                                                              | `rdpl` (la Surface), `tick` (l'heure du monde)                                                                                                                     | Non                                       |
| `dimension_change`   | Un joueur est arrivé dans une autre dimension                                                                                                                                                                                                                                                  | `rdpl`, `player`, `from`, `to` (numéros de dimension)                                                                                                              | Non                                       |
| `loot_drop`          | Un mob est mort et ses objets sont sur le point d'apparaître (`"cancel"` les efface)                                                                                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                                | Non                                       |
| `loot_roll`          | Une table de butin vient d'être tirée et ses objets sont sur le point d'apparaître : un coffre, un bloc, un mob ou une prise de pêche. `"cancel"` les efface                                                                                                                                   | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                  | Oui, et il efface les objets              |
| `entity_travel`      | Une entité est sur le point de passer dans une autre dimension                                                                                                                                                                                                                                 | `rdpl`, `entity`, `from`, `to` (numéros de dimension)                                                                                                              | Oui, et l'entité reste où elle est        |
| `rocket_launch`      | Une fusée (Galacticraft, Extra Planets ou GalaxySpace) décolle vers l'espace : par un contrôleur de lancement après que les portes et le contrôle de niveau sont passés (`"cancel"` la fait revenir), ou vers la carte des planètes (`to` est sa dimension actuelle, cancel ignoré)            | `rdpl`, `entity` (la fusée), `rocket` (la même), `player` (un passager, vide pour une fusée sans pilote), `from`, `to`                                             | Oui, et la fusée fait demi-tour           |
| `rocket_land`        | Une fusée (Galacticraft, ExtraPlanets ou GalaxySpace) s'est posée sur une plateforme d'atterrissage après un vol                                                                                                                                                                               | `rdpl`, `entity` (la fusée), `player` (un passager, vide si elle est sans pilote), `to` (la dimension où elle s'est posée)                                         | Non                                       |
| `mod_event`          | L'événement nommé par `class` se déclenche sur le serveur                                                                                                                                                                                                                                      | `rdpl`, `event`, `player`                                                                                                                                          | Oui, quand cet événement peut être annulé |
| `pregen_done`        | Une prégénération est terminée. Une prégénération arrêtée ne le déclenche pas                                                                                                                                                                                                                  | `rdpl`                                                                                                                                                             | Non                                       |
| `map_reset`          | Une réinitialisation de carte est terminée                                                                                                                                                                                                                                                     | `rdpl`, `swept`                                                                                                                                                    | Non                                       |
| `firework_burst`     | Une fusée d'un objet avec un `firework` explose                                                                                                                                                                                                                                                | `rdpl`, `firework`, `pos`                                                                                                                                          | Non                                       |
| `bell_ring`          | Un bloc de cloche d'un pack est sur le point de sonner, par un clic, un projectile ou la redstone (`"cancel"` arrête la sonnerie)                                                                                                                                                              | `rdpl`, `pos`, `state`, `player` (aucun si aucun joueur ne l'a fait sonner)                                                                                        | Oui, et la cloche reste muette            |
| `portal_lit`         | Un cadre de portail de dimension est allumé, par son allumeur ou par un fluide                                                                                                                                                                                                                 | `rdpl`, `pos` (le premier bloc du portail), `player` (aucun pour un fluide), `portal`                                                                              | Non                                       |
| `portal_travel`      | Un joueur traverse un bloc de portail de dimension                                                                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portal`                                                                                                                                  | Non                                       |
| `gate_unlock`        | Une porte s'ouvre pour un joueur, au même moment que `gate_open`                                                                                                                                                                                                                               | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `gate_refused`       | Une porte renvoie un joueur                                                                                                                                                                                                                                                                    | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `portway_activate`   | Un joueur active un portway par un clic droit                                                                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                      | Non                                       |
| `portway_travel`     | Un trajet par portway a passé toutes les vérifications et va avoir lieu                                                                                                                                                                                                                        | `rdpl`, `player`, `from` (le portway quitté, vide pour un objet), `to` (la cible), `portway` (la cible), `network`                                                 | Oui, le trajet est refusé                 |
| `board_move`         | Un coup a été joué dans un jeu de plateau, par un joueur ou par l'ordinateur                                                                                                                                                                                                                   | `rdpl`, `pos`, `player` (le premier détenteur en ligne du camp qui a joué, vide quand l'ordinateur a joué), `board`, `game`, `side`, `from`, `to`, `piece`         | Non                                       |
| `board_end`          | Une partie de plateau est terminée, par un résultat, un abandon, un accord ou la pendule. Terminer un plateau avec `game board end` ne le déclenche pas                                                                                                                                        | `rdpl`, `pos`, `board`, `game`, `winner` (un nom de camp, ou `draw`), `reason`                                                                                     | Non                                       |
| `container_open`     | Un joueur ouvre un bloc conteneur du pack                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                                               | Non                                       |
| `gate_open`          | Une porte s'ouvre pour un joueur                                                                                                                                                                                                                                                               | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `card_show`          | Une règle de carte a montré sa carte à un joueur                                                                                                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                                                                           | Non                                       |
| `hearts_change`      | Une récompense ou une perte de cœurs a été accordée à un joueur                                                                                                                                                                                                                                | `rdpl`, `player`, `reward` (le `id` de l'entrée), `loss`                                                                                                           | Non                                       |
| `player_downed`      | Un joueur tombe à terre au lieu de mourir, voir la section sur la mise à terre                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (l'entité qui a porté le coup, ou vide)                                                                                                     | Non                                       |
| `player_revived`     | Un joueur à terre est relevé par un coéquipier                                                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (celui qui l'a relevé)                                                                                                                      | Non                                       |
| `exposure_level`     | Le niveau d'un joueur face à un danger change, à la hausse ou à la baisse                                                                                                                                                                                                                      | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                           | Non                                       |
| `order_done`         | Une commande de travail a été remplie, une fois pour chaque joueur qu'elle récompense                                                                                                                                                                                                          | `rdpl`, `player`, `sign` (le mot `sign` de la commande)                                                                                                            | Non                                       |
| `round_start`        | Une manche commence, après la répartition des équipes                                                                                                                                                                                                                                          | `rdpl`                                                                                                                                                             | Non                                       |
| `round_end`          | Une manche se termine, par le temps, le score, un vainqueur ou une réinitialisation                                                                                                                                                                                                            | `rdpl`, `objective` (l'objectif terminé), `winner` (l'équipe gagnante ou le nom affiché du joueur, vide s'il n'y en a pas)                                         | Non                                       |
| `team_join`          | Un joueur rejoint une équipe, par une commande, une carte, un choix ou un tirage                                                                                                                                                                                                               | `rdpl`, `player`, `team` (le nom de l'équipe), `teamName` (son nom affiché)                                                                                        | Non                                       |
| `team_leave`         | Un joueur quitte une équipe, y compris en passant dans une autre                                                                                                                                                                                                                               | `rdpl`, `player`, `team` (le nom de l'équipe), `teamName` (son nom affiché)                                                                                        | Non                                       |
| `intro_done`         | Un joueur a terminé l'introduction du monde                                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_logout`      | Un joueur quitte                                                                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_respawn`     | Un joueur a réapparu                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_death`       | Un joueur est en train de mourir                                                                                                                                                                                                                                                               | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                         | Non                                       |
| `entity_death`       | Une entité vivante autre qu'un joueur est en train de mourir                                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                         | Non                                       |
| `entity_phase`       | Une variante d'entité passe dans une autre phase de vie ou revient à sa base, voir la section sur les phases. Ne se déclenche pas pour un joueur                                                                                                                                               | `rdpl`, `entity`, `from`, `to` (numéros de phase, `0` pour la base)                                                                                                | Non                                       |
| `entity_tick`        | Toutes les `every` ticks (20) pour chaque entité chargée qui n'est pas un joueur. Filtres : `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                     | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                       | Non                                       |
| `projectile_hit`     | Une flèche, une boule de feu ou un objet lancé touche une entité ou un bloc. `entity` est le projectile, donc le filtre `entity` le nomme, comme `minecraft:arrow`. Filtres : `entity`, `dimension`, `biomes`                                                                                  | `rdpl`, `entity` (le projectile), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quand un joueur l'a tiré)                                 | Oui, et l'impact s'arrête                 |
| `block_interact`     | Un joueur fait un clic droit sur un bloc                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                 | Oui                                       |
| `item_use`           | Un joueur fait un clic droit avec un objet, dans les airs ou sur un bloc. Un clic sur un bloc peut le déclencher pour le bloc puis à nouveau pour l'objet                                                                                                                                      | `rdpl`, `pos` (nul pour un clic dans les airs), `player`, `item`, `hand`, et `state` quand un bloc a été cliqué                                                    | Oui                                       |
| `block_click`        | Un joueur fait un clic gauche ou droit sur un bloc (`"cancel"` l'arrête)                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                 | Oui                                       |
| `entity_interact`    | Un joueur fait un clic droit sur une entité (`"cancel"` l'arrête)                                                                                                                                                                                                                              | `rdpl`, `entity`, `player`, `hand`                                                                                                                                 | Oui                                       |
| `chat`               | Un joueur envoie un message dans le chat. Un script qui renvoie le texte `"cancel"` annule le message ; tout autre texte qu'il renvoie remplace le message                                                                                                                                     | `rdpl`, `player`, `message`                                                                                                                                        | Oui                                       |
| `command_run`        | Une commande est sur le point de s'exécuter (`"cancel"` l'arrête)                                                                                                                                                                                                                              | `rdpl`, `command`, `args`, `sender`, `player` (quand un joueur l'a envoyée)                                                                                        | Oui                                       |
| `explosion`          | Une explosion est sur le point de détruire des blocs. `"cancel"` garde les blocs ; les entités sont tout de même blessées                                                                                                                                                                      | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                  | Oui                                       |
| `advancement`        | Un joueur obtient un progrès                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `id`                                                                                                                                             | Non                                       |
| `container_close`    | Un joueur ferme un bloc conteneur du pack                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                                               | Non                                       |
| `inventory_change`   | Un emplacement de l'inventaire d'un joueur change. Pendant qu'une fenêtre comme un coffre est ouverte, le changement est signalé à sa fermeture                                                                                                                                                | `rdpl`, `player`, `slot`, `item`                                                                                                                                   | Non                                       |
| `server_started`     | Le serveur a démarré                                                                                                                                                                                                                                                                           | `rdpl` (la Surface)                                                                                                                                                | Non                                       |
| `server_stopping`    | Le serveur est sur le point de s'arrêter                                                                                                                                                                                                                                                       | `rdpl` (la Surface)                                                                                                                                                | Non                                       |
| `level_tick`         | Toutes les `every` ticks (20), dans chaque dimension                                                                                                                                                                                                                                           | `rdpl`, `tick`, `dimension`                                                                                                                                        | Non                                       |
| `detector_change`    | Un bloc du pack avec une clé `detector` voit sa puissance redstone s'allumer ou s'éteindre. Filtres : `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                      | Non                                       |
| `block_random_tick`  | Un bloc reçoit un tick aléatoire                                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`                                                                                                                                             | Non                                       |
| `block_fall_start`   | Un bloc commence à tomber                                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `entity`                                                                                                                                   | Non                                       |
| `block_fall_end`     | Un bloc qui tombe atterrit et est posé à l'endroit où il se pose. Il ne se déclenche pas quand le bloc se brise à la place                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity`                                                                                                                                   | Non                                       |
| `block_pick`         | Un joueur en créatif prend un bloc avec le bouton du milieu                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                           | Non                                       |
| `item_consume`       | Un joueur finit d'utiliser un objet, comme manger ou boire                                                                                                                                                                                                                                     | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `item_craft`         | Un joueur retire un objet fabriqué ou cuit d'une grille de fabrication ou d'un four                                                                                                                                                                                                            | `rdpl`, `player`, `item`, `source` (`"craft"` ou `"smelt"`)                                                                                                        | Non                                       |
| `item_pickup`        | Un joueur ramasse un objet lâché                                                                                                                                                                                                                                                               | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `item_toss`          | Un joueur lâche un objet                                                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `block_harvest`      | Un joueur récolte une culture mûre par un clic droit, voir la section sur la récolte au clic droit                                                                                                                                                                                             | `rdpl`, `pos`, `state` (la culture avant sa récolte), `player`, `fortune`, `replant`                                                                               | Non                                       |
| `trade`              | Un joueur termine un échange avec un villageois                                                                                                                                                                                                                                                | `rdpl`, `entity` (le villageois), `player`, `item` (ce que le joueur a obtenu), `bought`, `boughtSecond`, `sold` (piles d'objets de l'échange)                     | Non                                       |
| `weight_tier`        | Le poids porté par un joueur passe dans un autre palier de la règle des poids d'objets, ou sort de tous les paliers                                                                                                                                                                            | `rdpl`, `player`, `from`, `to` (numéros de palier comptés à partir de `0`, `-1` pour aucun palier)                                                                 | Non                                       |
| `structure_place`    | Une structure d'un pack est écrite dans le monde : une carte de structure, un donjon ou une parcelle de village. Elle se déclenche une fois pour chaque structure, dans le chunk qui contient son origine, et s'exécute pendant la génération du monde                                         | `rdpl`, `pos` (l'origine de la structure), `id` (la clé de la structure), `dimension`                                                                              | Non                                       |
| `structure_respawn`  | Une structure qui réapparaît a été réinitialisée (sa règle `respawn` a été exécutée)                                                                                                                                                                                                           | `rdpl`, `pos` (l'origine de la structure), `id` (la clé de la structure), `dimension`                                                                              | Non                                       |
| `raid_start`         | Un raid commence, sans joueur                                                                                                                                                                                                                                                                  | `rdpl`, `raid` (l'identifiant du raid), `waves` (le nombre de vagues qu'il compte)                                                                                 | Non                                       |
| `raid_wave`          | Une vague d'un raid arrive, sans joueur                                                                                                                                                                                                                                                        | `rdpl`, `raid`, `wave` (la vague arrivée), `waves`                                                                                                                 | Non                                       |
| `raid_end`           | Un raid se termine, gagné ou perdu, sans joueur                                                                                                                                                                                                                                                | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` pour une victoire)                                                                                                  | Non                                       |
| `dialog_pick`        | Un joueur choisit une réplique, après ses `sets`, `runs`, `card` et `loot`, avant que la discussion passe à son nœud suivant                                                                                                                                                                   | `rdpl`, `dialog`, `node`, `reply` (le numéro choisi), `text` (le texte de la réplique)                                                                             | Non                                       |
| `dialog_end`         | Une discussion se termine, après l'exécution de sa fonction `closes`                                                                                                                                                                                                                           | `rdpl`, `dialog`, `node`                                                                                                                                           | Non                                       |
| `environment_change` | Un environnement s'active ou se désactive dans une dimension, par une commande ou une saison. Charger un monde sauvegardé ne le déclenche jamais                                                                                                                                               | `rdpl`, `dimension`, `environment` (le premier environnement activé, ou vide), `entered` et `left` (listes de noms), `pos` (le point d'apparition de la dimension) | Non                                       |
| `dice_roll`          | Un jet de `/rdplserver game` ou d'un objet qui `rolls` est annoncé, après ses règles de carte                                                                                                                                                                                                  | `rdpl`, `pos`, `player` (aucun pour la console ou un bloc de commande), `what`, `total`                                                                            | Non                                       |
| `key_press`          | Un joueur appuie sur une touche d'un pack, après le démarrage de son `runs`. Le `cooldown` de la touche s'applique d'abord, donc un appui pendant ce délai ne déclenche rien. Voir Fichiers de touches                                                                                         | `rdpl`, `player`, `keybind` (l'id de la touche)                                                                                                                    | Non                                       |
| `stage_change`       | Une étape est ajoutée à un joueur ou retirée, par une commande, un script ou un autre mod, sur les étapes de tag d'un pack ou sur GameStages quand il est présent. Elle ne se déclenche qu'une fois par vrai changement : ajouter une étape que le joueur possède déjà ne déclenche rien       | `rdpl`, `player`, `stage` (le nom de l'étape), `change` (`"added"` ou `"removed"`), `added` (`true` pour une étape ajoutée)                                        | Non                                       |
| `air_click`          | Un joueur fait un clic gauche dans le vide : le bras se balance sans bloc ni entité touchée. Il ne se déclenche que pour la main principale, jamais quand le même tick a touché une entité ou un bloc, jamais quand le serveur trouve un bloc à portée du joueur, et jamais pour un spectateur | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                      | Non                                       |

Un script dont la valeur finale est le texte `"cancel"` annule l'événement là où le tableau indique que cela fonctionne. Un événement déjà annulé par une règle de zone ou par un autre mod n'atteint jamais un script. `entity_despawn` ne se déclenche pas pour les morts, les déchargements de chunks ni `/kill`.

`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel` et `mod_event` ne lisent que certaines clés de filtre :

- `player_tick` et `dimension_change` lisent `dimension` et `item`.
- `loot_drop`, `entity_travel`, `map_reset`, `card_show`, `order_done`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier` et `dice_roll` lisent `dimension`, `entity`, `item` et `rank`.
- `loot_roll` lit `dimension`, `entity`, `table` et `targetType`.
- `block_interact` et `block_harvest` lisent toutes les clés.
- `bell_ring` lit `dimension` et `block`.
- `entity_tick` lit `dimension`, `entity`, `biomes` et `caveRegions` ; `projectile_hit` lit `dimension`, `entity` et `biomes`, où `entity` nomme le projectile.
- `structure_place` et `structure_respawn` lisent `dimension`, `biomes` et `caveRegions` ; `environment_change` lit `dimension`.
- `biomes` et `caveRegions` sont aussi lus par chaque type ci-dessus qui lit `dimension`, sauf `mod_event`.
- `mod_event` lit `dimension` et `rank`.
- `server_tick` ne lit aucune clé.
- `key_press` lit `dimension` et `keybind`.
- `rocket_launch` et `rocket_land` lisent `dimension` et `entity`.
- `stage_change` lit `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` et `change`.
- `air_click` lit `dimension`, `item`, `biomes` et `caveRegions`.

`rank` prend la clé d'une définition de rang, ou une liste de clés, et correspond quand l'entité concernée par l'événement porte l'un de ces rangs. Une clé sans espace de noms prend l'espace de noms du fichier de pack dans lequel se trouve le filtre. Les événements dont l'entité n'a pas de rang ne correspondent jamais à un filtre `rank`. `rdpl.rank(entity)` donne à un script la même clé sous forme de texte, ou une chaîne vide pour une entité sans rang. Le rang d'un mob est tiré quand il rejoint le monde, et `entity_spawn` s'exécute après, donc `rdpl.rank(entity)` répond déjà dans un script `entity_spawn`.

Si le filtre contient une clé que l'événement ne lit pas, l'entrée est ignorée et le journal indique `the <event> event does not read the filter key '<key>', skipping the entry`.

Autres points sur ces événements :

- `entity` accepte des identifiants et les types `#monster`, `#creature`, `#ambient`, `#water_creature` et `#skeleton`.
- Dans `loot_drop`, `entity` est le mob mort et `item` est l'objet que tient son tueur. Dans `entity_travel`, `entity` est l'entité qui voyage.
- `loot_roll` se déclenche une fois pour chaque tirage d'une table de butin, après la suppression des objets désactivés. Il se déclenche pour toutes les tables de butin, y compris celle de la mort d'un mob, si bien qu'une mort déclenche à la fois `loot_drop` et `loot_roll`. `entity` est le mob auquel appartient la table, et il est vide pour un coffre. `player` est le joueur qui a tué le mob ou ouvert le coffre, et il est vide quand aucun joueur n'a causé le tirage, comme avec un entonnoir ou une commande. `pos` est la position du mob, sinon celle du joueur, sinon l'origine du monde.
- `table` et `targetType` acceptent une valeur ou une liste. `table` correspond à l'identifiant complet (`shrine:chests/vault`) ou à l'identifiant sans son espace de noms (`chests/vault`). `targetType` vaut `chest` pour un chemin qui commence par `chests/`, `block` pour `blocks/`, `entity` pour `entities/`, `fishing` pour `gameplay/fishing` et `other` pour tout autre chemin.
- Un script `loot_roll` ne se déclenche pas de nouveau pour un tirage que ses propres commandes provoquent.
- `player_tick` et `server_tick` s'exécutent toutes les 20 ticks, sauf si `every` indique autre chose.
- `server_tick` s'exécute une fois pour le serveur, sur l'horloge de la Surface, et n'a pas de joueur.
- `detector_change` se déclenche à la fin du tick du monde, après que l'état `powered` du bloc a changé. `state` est l'état du détecteur après le basculement et `powered` est la nouvelle valeur. Il n'a pas de joueur et ne peut pas être annulé, donc un `runs` qui demande un joueur est refusé. Un détecteur posé à côté d'une puissance redstone ne se déclenche pas pour la puissance qu'il avait déjà.

Un script d'un des nouveaux types d'événements qui échoue ou dépasse la limite de temps est désactivé jusqu'au prochain rechargement, et le journal indique `Script <name> is turned off until the next reload`. Les scripts des autres événements continuent de tourner.

Les nouveaux types :

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` se déclenche une fois, dans la Surface, quand une réinitialisation de carte se termine ; `swept` est le nombre d'entités retirées par la réinitialisation. Il n'a ni `entity` ni `player`.
- `gate_open` se déclenche quand une porte s'ouvre pour un joueur, ce qui arrive aussi quand une carte ou une commande l'ouvre ; `gate` est la clé de la porte. `gate_unlock` se déclenche au même moment ; `gate_refused` se déclenche chaque fois qu'une porte renvoie un joueur, depuis un portail, un portway ou une amélioration de conteneur.
- `portal_lit` et `portal_travel` désignent le bloc de portail dans `portal`, `portway_activate` et `portway_travel` le bloc de portway dans `portway` et son `network`. `portway_travel` règle aussi `from` sur le portway quitté, vide pour un objet, et `to` sur celui vers lequel il voyage ; `container_open` désigne le bloc de conteneur dans `container`. Chacun lit les clés de filtre `dimension`, `entity`, `item`, `rank`, `biomes` et `caveRegions`, ainsi que la clé de son propre nom : `gate` pour `gate_open`, `gate_unlock` et `gate_refused`, `portal`, `portway` ou `container`. La valeur est un identifiant, un chemin seul comme `ember_portal`, ou une liste de ceux-ci.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` se déclenche quand une fusée d'un objet avec un `firework` explose ; `firework` est le nom de l'objet et `pos` la position du bloc où a lieu l'explosion. Il n'a pas de `player`.
- `card_show` se déclenche après qu'une règle de carte a montré sa carte à un joueur ; `card` est la clé de la règle.
- `board_move` se déclenche après qu'un coup est joué, avant que la partie qu'il termine soit fermée ; `from` et `to` sont les cases sous forme de texte, comme `e2`. `player` est le premier joueur en ligne qui détient le camp ayant joué, et il est vide quand l'ordinateur a joué. `board_end` se déclenche quand le résultat est fixé ; il n'a pas de `player`. Les deux placent `pos` à la position de départ du plateau.
- `bell_ring` se déclenche côté serveur juste avant que la cloche d'un pack sonne, qu'un joueur l'ait cliquée, qu'un projectile l'ait touchée ou que la redstone l'ait alimentée. `pos` et `state` sont ceux de la cloche, `player` est le joueur qui l'a cliquée et il est vide pour un projectile ou la redstone, et `"cancel"` laisse la cloche muette. Elle lit le filtre `block` en plus de `dimension`.
- Un `projectile_hit` annulé laisse le projectile poursuivre sa course : il n'est pas retiré, n'inflige aucun dégât et ne se plante pas. L'entrée s'exécute une fois pour chaque entité ou bloc que traverse le projectile, et les ticks suivants à l'intérieur de la même cible sont annulés sans l'exécuter à nouveau. Un mur épais l'exécute une fois pour chaque bloc que traverse le projectile.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` se déclenche après qu'une récompense ou une perte de cœurs a été accordée et que les cœurs ont été appliqués ; `reward` est le `id` de l'entrée et `loss` vaut `true` pour une perte. Il lit les clés de filtre `dimension`, `entity`, `item`, `rank`, `biomes` et `caveRegions`, comme `player_downed`, `player_revived` et `exposure_level`.
- `player_downed` se déclenche après les règles de carte pour un joueur tombé à terre ; `by` est l'entité qui a porté le coup, vide s'il n'y en avait pas. `player_revived` se déclenche après qu'un coéquipier a relevé un joueur ; `by` est celui qui l'a relevé.
- `exposure_level` se déclenche après les cartes quand le niveau d'un joueur face à un danger change ; `hazard` est le nom de fichier du danger, `from` et `to` sont les anciens et nouveaux niveaux, et `0` signifie non exposé. Il ne se déclenche pas pour la première lecture après qu'un joueur a rejoint la partie.
- `round_start` se déclenche une fois, dans la Surface, quand une manche commence, avant les cartes `round_start`. `round_end` se déclenche une fois, dans la Surface, quand l'objectif d'une manche se termine, avant les cartes `round_end` ; `objective` est le nom de l'objectif et `winner` le nom affiché du vainqueur, vide quand la manche n'en a pas. Ni l'un ni l'autre n'a d'`entity` ni de `player`, et aucun ne lit de clé de filtre.
- `team_join` et `team_leave` se déclenchent après les cartes `team_joined` et `team_left`, pour un joueur en ligne ; `team` est le nom de l'équipe et `teamName` le nom sous lequel elle est affichée. Passer d'une équipe à une autre déclenche `team_leave` puis `team_join`. `intro_done` se déclenche après qu'un joueur a terminé l'introduction du monde, à chaque affichage. Les trois lisent les clés de filtre `dimension`, `entity`, `item`, `rank`, `biomes` et `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` se déclenche pour chaque jet qui désigne ce qui a été lancé : `coin`, une notation comme `2d6`, un dé du pack ou un paquet. `what` est ce nom, avec la notation écrite comme la clé de carte `roll` la lit, et `total` est le nombre obtenu par le jet (un paquet donne la place de la carte tirée dans le paquet, comptée à partir de 1). Les jets qui désignent un joueur, une équipe ou un gagnant de départage ne déclenchent rien. Il lit `dimension`, `entity`, `item` et `rank`.
- `order_done` se déclenche quand une commande de travail est remplie, une fois pour chaque joueur qu'elle récompense, après les récompenses propres à la commande ; `sign` est le mot `sign` de la commande, vide quand elle n'en a pas.
- `player_logout` se déclenche quand un joueur quitte le serveur. `player_respawn` se déclenche après qu'un joueur a réapparu ou est revenu de l'End.
- `player_death` se déclenche quand un joueur meurt et `entity_death` quand toute autre entité vivante meurt, toutes deux avant les drops. Elles ont `attacker` et `damageType` comme `entity_hurt`, et `"cancel"` ne fait rien pour elles. `entity` est celle qui est morte.
- `block_interact` se déclenche côté serveur quand un joueur fait un clic droit sur un bloc, une fois par main. Il a `state`, `facing` (la face cliquée, sous forme de texte) et `hand`, et `"cancel"` arrête le clic. Il lit le filtre `block` en plus de `dimension`, `entity` et `item`.
- `entity_hurt` reçoit aussi `hurt`. `hurt.getAmount()` donne les dégâts et `hurt.setAmount(value)` les remplace par un nombre égal ou supérieur à zéro. Les deux correspondent aux dégâts avant armure, donc l'armure et les enchantements réduisent toujours ce que l'entité subit au final ; zéro annule les dégâts du coup.
- `loot_drop` supprime tous les drops du mob quand le script renvoie `"cancel"`.
- `block_break` reçoit `drops`, un objet avec `drops.clear()`, qui retire tous les drops du bloc, et `drops.add(item, count)`, qui ajoute une pile d'au plus 32 par casse. Il ne modifie les drops que lorsque le bloc lâche des objets et que la casse n'est pas annulée.

`drops`, dans `loot_drop`, est la liste de ce que le mob laisse tomber. `drops.size()` les compte, `drops.stack(index)` est la pile d'objets à un index, `drops.remove(index)` en retire une, `drops.clear()` les retire toutes, et `drops.add(item, count)` ajoute une pile qui apparaît à l'endroit où le mob est mort. Un script peut ajouter au plus 32 piles par mort. En ajouter davantage arrête le script avec `A loot_drop script can add at most 32 stacks`, et un objet inconnu ou un nombre inférieur à 1 l'arrête avec `Unknown item`, comme toute erreur de script.

`drops`, dans `loot_roll`, est la liste que la table a tirée, et elle a les mêmes méthodes. La limite de 32 piles vaut par tirage, et l'erreur affiche `A loot_roll script can add at most 32 stacks`.

`mod_event` permet à un script d'écouter un événement d'un autre mod, ou d'un événement du jeu lui-même, par son nom de classe. Mettez le nom complet de la classe dans `class`. Le journal signale l'entrée et l'ignore dans les cas suivants :

- `class` manque : `a mod_event needs a class`.
- La classe n'existe pas : `the class <name> was not found`.
- La classe n'est pas une classe d'événement qu'on peut écouter : `the class <name> is not a Forge event`.
- `bus` ne nomme aucun bus connu : `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- La classe est abstraite et `subclasses` n'est pas `true` : `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge publie la plupart des événements sur le bus `forge`, celui par défaut. Quelques événements de génération du monde du package `net.minecraftforge.event.terraingen` ont leur propre bus. Sur `terrain_gen` : `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` et `BiomeEvent$CreateDecorator`. Sur `ore_gen` : `OreGenEvent$Pre`, `OreGenEvent$Post` et `OreGenEvent$GenerateMinable`. Les autres événements de ce package, comme `PopulateChunkEvent$Pre` et `DecorateBiomeEvent$Post`, restent sur `forge`. Une entrée dont la classe est postée sur un autre bus que son `bus` est gardée, et le journal avertit `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Chaque entrée gardée écrit dans le journal la ligne `mod_event hears <name> on the <bus> bus`, pour qu'on voie à quoi chaque entrée écoute.

Seule la classe exacte compte, sauf si `subclasses` vaut `true`. Avec lui, un événement de n'importe quelle classe qui hérite de `class` déclenche aussi le script, et la ligne du journal se termine par `, and every event that extends it`. Le script ne tourne que sur le thread du serveur, dans le monde de l'entité ou de l'événement, ou dans la Surface quand l'événement n'en a aucun. Un événement de la même classe que celui que le script provoque lui-même ne le relance pas. Le script reçoit `rdpl`, `event` (l'objet événement) et `player` (le joueur concerné par l'événement, ou `null`). Pour une mise à jour d'enclume (`net.minecraftforge.event.AnvilUpdateEvent`), c'est le joueur à l'enclume, et le script tourne dans la dimension de ce joueur. Pour un événement de niveau d'enchantement (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`), le script tourne dans la dimension de la table, `pos` est la table, et `player` est le joueur le plus proche à moins de 8 blocs, ou `null`. Le `filter` d'un `mod_event` accepte `dimension`, et `rank` pour l'entité concernée par l'événement. `every` et les autres clés fonctionnent comme pour tout événement. Un résultat `"cancel"` annule l'événement quand il peut l'être.

#### Crochets hors du bus du chargeur

Certains mods gardent leur propre bus d'événements et ne publient jamais sur Forge. Une entrée `mod_event` avec un `hook` au lieu d'un `class` enregistre un seul écouteur sur ce bus, par une méthode que le mod propose à cet effet, et lance le script chaque fois que le mod appelle l'écouteur.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Clé      | Requis | Valeur | Rôle                                                                                                                                                                            |
| -------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | oui    | texte  | Le nom complet de la classe qui porte la méthode, ou la classe qui porte `field`                                                                                                |
| `field`  | non    | texte  | Un champ statique de `class` dont la valeur est l'objet sur lequel appeler la méthode. Omettez-le quand la méthode est statique                                                 |
| `method` | oui    | texte  | La méthode qui reçoit l'écouteur. Elle doit prendre exactement un paramètre, et ce paramètre doit être une interface. Nommez une surcharge parmi plusieurs par `register(Type)` |

Une entrée prend `hook` ou `class`, jamais les deux, et `hook` n'est lu que pour un `mod_event`. `every`, `filter` avec `dimension` et `rank`, et les autres clés fonctionnent comme pour tout `mod_event`. Le script reçoit `args`, la liste des arguments que le mod a passés à l'écouteur, et `rdpl`. Il reçoit aussi `player` quand un des arguments est un joueur. Un résultat `"cancel"` n'est renvoyé au mod que lorsque la méthode de l'écouteur renvoie un booléen.

Quand le mod appelle l'écouteur sur le thread du serveur, le script tourne aussitôt. Un appel depuis le thread principal du client est abandonné. Un appel depuis un autre thread pendant qu'un serveur tourne est mis dans une file de 256, que le tick suivant du serveur lance en l'exécutant, et le mod reçoit tout de suite la valeur zéro. Une fois la file pleine, les nouveaux appels sont abandonnés. Sans serveur en marche, l'appel est abandonné.

Une classe pas encore chargée, ou un champ sans valeur avant le démarrage du serveur, n'est pas une erreur : l'entrée attend et réessaie une fois le serveur démarré. Lors d'un rechargement après le démarrage du serveur, le même cas est refusé aussitôt. Un rechargement n'enregistre pas de second écouteur pour un crochet qui en a déjà un.

| Cas                                          | Ligne de journal                                                                                                |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| Pas prêt avant le démarrage du serveur       | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                         |
| Écouteur enregistré, première fois seulement | `<id>: mod_event hook registered one listener through <key>`                                                    |
| Entrée chargée, à chaque chargement          | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                    |
| Classe absente                               | `<id>: hook class <class> was not found, ignoring it`                                                           |
| Champ absent                                 | `<id>: hook field <field> was not found in <class>, ignoring it`                                                |
| Champ illisible                              | `<id>: hook field <field> could not be read: <error>, ignoring it`                                              |
| Champ vide                                   | `<id>: hook field <field> of <class> has no value, ignoring it`                                                 |
| Méthode absente                              | `<id>: hook method <method> was not found in <class>, ignoring it`                                              |
| Plusieurs surcharges                         | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`              |
| Pas statique, sans champ                     | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                             |
| Mauvais nombre de paramètres                 | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                         |
| Le paramètre n'est pas une interface         | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                     |
| Échec de l'appel du mod                      | `<id>: the mod_event hook call <key> failed: <error>`                                                           |
| `hook` sur un autre type d'événement         | `<id>: hook is only read for a mod_event, ignoring the entry`                                                   |
| `hook` et `class` ensemble                   | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                              |
| `class` ou `method` manquant                 | `<id>: a hook needs a class and a method, ignoring it`                                                          |
| File d'attente pleine                        | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, une fois par rafale |

Dans ces lignes, `<id>` est le namespace du pack et le fichier de l'entrée, et `<key>` est la classe, le champ s'il y en a un, et la méthode écrite `class.field#method`, comme `mymod.api.MyBus.INSTANCE#register`.

#### Messages d'un client

Un script client envoie un message au serveur avec `rdpl.send(name, values)`, et une entrée d'événement de script nommée `pack:<name>` avec `"from": "client"` le reçoit. Le serveur n'écoute que ce que l'entrée accepte.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

Côté client, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` l'envoie. Le nom est `<namespace>:<path>` en minuscules, et l'`event` de l'entrée vaut `pack:` suivi de ce nom.

| Clé       | Requis          | Valeur               | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------- | --------------- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`    | non             | `server` ou `client` | `server` | `client` fait entendre à l'entrée les messages des clients, et eux seuls : un événement `pack:` émis par un script serveur ne lui parvient jamais. Lu seulement pour un événement `pack:`. Toute autre valeur est consignée et l'entrée ignorée                                                                                                                                                                          |
| `accepts` | `from` `client` | objet                | aucun    | Les valeurs que le message peut contenir, une règle par nom. Une liste donne les textes ou nombres autorisés. `{ "min": 1, "max": 5 }` est un nombre dans cet intervalle. `{ "length": 40 }` est un texte d'au plus ce nombre de caractères. Chaque valeur nommée doit être présente, et toute autre valeur fait rejeter tout le message. Lu seulement pour une entrée `from` `client`, et l'entrée est ignorée sans lui |
| `every`   | non             | entier, ticks        | `1`      | Pour une entrée `from` `client`, le délai minimal entre deux messages de ce nom venant d'un même joueur. Un message plus rapproché est rejeté, sans rien consigner                                                                                                                                                                                                                                                       |

Le script de l'entrée tourne sur le serveur, pour le joueur qui envoie. Il reçoit `rdpl`, `player`, `pos` (le bloc où se tient le joueur) et `message`, un objet contenant les valeurs vérifiées. Celles-ci ne sont jamais réparties dans les autres noms : un client ne peut donc pas écraser `rdpl` ou `player`. Les `runs`, `when`, `cancel` et `deny` de l'entrée fonctionnent comme pour toute entrée.

Un message contient un objet plat de textes, de nombres et de `true` ou `false`, d'au plus 2048 octets de JSON, sous un nom d'au plus 96 caractères. `rdpl.send` refuse un mauvais nom, une valeur imbriquée ou un texte trop long comme erreur de script, et n'envoie rien. Le serveur rejette un message sans entrée correspondante, un message que les règles `accepts` ne valident pas, ou un message mal formé ou trop gros. Un rejet est consigné une fois par nom et par raison, jusqu'au prochain rechargement :

`Client message '<name>' from <player> dropped: <reason>`

où la raison vaut `no entry`, `not accepted` ou `malformed`. Une entrée avec un `from` inconnu, une entrée `from` `client` sans `accepts`, un nom qui ne commence pas par `pack:`, ou un `accepts` sur une entrée qui n'est pas `from` `client`, est consignée et ignorée. Une mauvaise règle dans `accepts` ignore aussi l'entrée.

### Fichiers de touches

`<namespace>/keybinds/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier déclare une touche. Le client l'ajoute à l'écran des commandes, sous sa `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quand le joueur appuie sur la touche, le client n'envoie au serveur que l'id de la touche. Le serveur démarre alors `runs` pour ce joueur, s'il y en a un, et déclenche toute entrée `key_press` de la touche. Les deux attendent `cooldown`, compté en ticks et vérifié côté client comme côté serveur. Le client ne peut que dire quelle touche déclarée a été pressée : une touche n'a donc besoin ni de script client ni d'une liste de valeurs acceptées.

L'id de la touche est son espace de noms et le nom de son fichier sans `.json`, comme `mypack:board`. Une entrée `key_press` le nomme avec la clé de filtre `keybind`.

`command` donne aux clients vanilla la même action par une commande de pack : l'exécuter fait ce qu'un appui fait, avec le même `cooldown`, la même fonction et la même entrée `key_press`.

Une touche est une fonctionnalité du client RDPL, comme une texture : un client vanilla n'a pas la touche. Sur 1.12.2, une touche ajoutée par un rechargement des ressources apparaît sans redémarrer.

| Clé        | Requis | Valeur            | Défaut | Rôle                                                                                                                                                                                                                                       |
| ---------- | ------ | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `key`      | oui    | nom de touche     | aucun  | Une touche connue du jeu, comme `key.keyboard.g`. Un nom inconnu est consigné et la touche n'est pas enregistrée                                                                                                                           |
| `name`     | oui    | texte             | aucun  | L'étiquette dans l'écran des commandes. Une clé de langue comme `key.mypack.board` y est traduite, un texte simple s'affiche tel quel. Un nom avec un deux-points, ou déjà utilisé par une autre touche, est consigné et le fichier ignoré |
| `category` | non    | texte             | `RDPL` | Le groupe où la touche se range dans l'écran des commandes                                                                                                                                                                                 |
| `runs`     | non    | texte             | aucun  | Démarré pour le joueur à chaque appui, sous les formes que prend `runs` dans un événement de script : une fonction, `card:<id>`, `dialog:<id>` ou `command:<line>`                                                                         |
| `cooldown` | non    | entier, ticks     | `0`    | Le délai minimal entre deux appuis sur cette touche. Une valeur inférieure à `0` compte comme `0`                                                                                                                                          |
| `command`  | non    | nom en minuscules | aucun  | Une commande de pack de ce nom, faite de lettres minuscules, de chiffres et de tirets bas. Elle demande un `runs` qui soit une fonction. Sinon la commande est consignée et abandonnée, et la touche fonctionne quand même                 |
| `requires` | non    | liste de chaînes  | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                   |

Un fichier sans `key` ni `name` est consigné et ignoré.

### Fichiers de noms de mods

`<namespace>/mod_names/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier renomme un mod chargé : son entrée dans la liste des mods de Forge, et la ligne de nom du mod que JEI et HWYLA affichent dans les infobulles d'objets, qui reprend le même nom.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Clé           | Requis        | Valeur             | Défaut | Rôle                                                                                                                     |
| ------------- | ------------- | ------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------ |
| `mod`         | oui           | identifiant de mod | aucun  | Le mod à renommer. Un fichier sans `mod` est consigné et ignoré                                                          |
| `name`        | l'un des deux | texte              | aucun  | Le nouveau nom du mod                                                                                                    |
| `description` | l'un des deux | texte              | aucun  | La nouvelle description du mod dans la liste des mods                                                                    |
| `requires`    | non           | liste de chaînes   | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition |

Un fichier doit avoir au moins l'un de `name` et `description`. Un mod qui n'est pas chargé est ignoré avec une ligne de journal, et quand deux fichiers nomment le même mod, le dernier remplace le premier. Les fichiers de noms de mods sont une fonctionnalité du client RDPL : ils sont donc désactivés quand l'option `vanillaClients` de la configuration du serveur est activée.

### Fichiers de HUD

`<namespace>/hud/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier dessine une rangée de parties sur le HUD en jeu. Le client la dessine à partir des valeurs synchronisées que lui envoie le serveur : un script serveur qui change une valeur synchronisée fait donc bouger la barre. Aucun script ne tourne côté client pour elle, sauf si une partie est de type `script`, voir [Scripts HUD](#scripts-hud).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

Les parties se placent sur une seule rangée, de gauche à droite, avec un petit espace entre elles. Une `line` ne prend aucune place dans la rangée. Les `x` et `y` de chaque partie la déplacent depuis sa place. Le `offset` du fichier déplace toute la rangée depuis son ancrage. Une partie inutilisable est consignée et ignorée, et un fichier sans aucune partie utilisable est consigné et ignoré.

Dans `value` et `max`, un `{name}` qui forme toute la valeur lit le nombre synchronisé de ce nom. Dans `text`, `{name}` est remplacé par la valeur synchronisée, et `{name|repli}` affiche le repli tant que rien n'est défini.

Quatre valeurs sont intégrées, et une partie les lit par leur nom dans `value`, `max` et `text`, comme une valeur synchronisée. Les vérifications `show` du fichier ne les voient pas :

| Nom             | Valeur                                                                                                                                         |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `screen_width`  | La largeur de l'écran en pixels à l'échelle de l'interface                                                                                     |
| `screen_height` | La hauteur de l'écran en pixels à l'échelle de l'interface                                                                                     |
| `mouse_x`       | La place horizontale de la souris en pixels à l'échelle de l'interface. Sans écran ouvert, elle lit le centre de l'écran                       |
| `mouse_y`       | La place verticale de la souris en pixels à l'échelle de l'interface, comptée depuis le haut. Sans écran ouvert, elle lit le centre de l'écran |

Une valeur synchronisée du même nom ne s'affiche jamais : c'est la valeur intégrée qui l'emporte.

Clés du fichier :

| Clé        | Requis | Valeur                                                                                               | Défaut     | Rôle                                                                                                            |
| ---------- | ------ | ---------------------------------------------------------------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes                                                                                     | aucun      | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents                     |
| `anchor`   | non    | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right` | `top_left` | Où se place la rangée sur l'écran. Toute autre valeur est consignée et le fichier ignoré                        |
| `offset`   | non    | `[x, y]`, deux nombres entiers                                                                       | `[0, 0]`   | Déplace la rangée depuis son ancrage, en pixels. Tout autre nombre d'éléments est consigné et le fichier ignoré |
| `show`     | non    | objet                                                                                                | toujours   | Quand la rangée s'affiche, avec les clés d'affichage ci-dessous                                                 |
| `parts`    | oui    | liste d'objets                                                                                       | aucun      | Les parties, dessinées de gauche à droite. Voir les clés de partie ci-dessous                                   |

Clés d'affichage. Sans `show`, la rangée s'affiche toujours, et chaque clé est testée au moment où la rangée est dessinée :

| Clé        | Requis | Valeur                                     | Défaut | Rôle                                                                                                                                                                             |
| ---------- | ------ | ------------------------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | non    | nom de valeur synchronisée                 | aucun  | La valeur synchronisée que testent les clés ci-dessous. Sans `synced`, elles ne testent rien                                                                                     |
| `is`       | non    | texte, nombre ou vrai/faux                 | aucun  | Avec `synced` : la valeur doit être égale à celle-ci                                                                                                                             |
| `isNot`    | non    | texte, nombre ou vrai/faux                 | aucun  | Avec `synced` : la valeur ne doit pas être égale à celle-ci                                                                                                                      |
| `atLeast`  | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre, égal ou supérieur à celui-ci                                                                                                      |
| `atMost`   | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre, égal ou inférieur à celui-ci                                                                                                      |
| `above`    | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre strictement supérieur à celui-ci                                                                                                   |
| `below`    | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre strictement inférieur à celui-ci                                                                                                   |
| `set`      | non    | booléen                                    | `true` | Avec `synced` : `true` exige que la valeur soit définie, y compris par un défaut. `false` n'affiche la rangée que tant que la valeur n'est pas définie                           |
| `data`     | non    | une vérification, ou une liste             | aucun  | Vérifications comme dans la section des données synchronisées, toutes doivent être vraies                                                                                        |
| `stage`    | non    | nom d'étape, ou une liste                  | aucun  | Affichée seulement tant que le client détient toutes les étapes listées                                                                                                          |
| `notStage` | non    | nom d'étape, ou une liste                  | aucun  | Masquée tant que le client détient l'une des étapes listées                                                                                                                      |
| `holds`    | non    | id d'objet, tag `#`, ou `*`                | aucun  | Affichée seulement tant que la main principale ou la main secondaire tient un objet correspondant                                                                                |
| `screen`   | non    | `none`, `any`, ou un nom de classe d'écran | `any`  | `none` n'affiche que sans écran ouvert, `any` seulement pendant qu'un écran est ouvert. Un nom de classe, comme `GuiInventory`, désigne cet écran, sans tenir compte de la casse |

Clés de partie. Chaque partie prend `type` (obligatoire), `x` et `y` (nombres entiers, `0` par défaut) et `alpha` (de 0 à 1, `1` par défaut) :

| Clé         | Utilisée par                               | Valeur                                                                     | Défaut                                                         | Rôle                                                                                                                                      |
| ----------- | ------------------------------------------ | -------------------------------------------------------------------------- | -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | chaque partie                              | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` ou `script` | aucun                                                          | La partie à dessiner. Toute autre valeur est consignée et la partie ignorée. Une partie `script` prend aussi `script` ou `scriptFile`     |
| `text`      | `text`                                     | texte avec `{name}` ou `{name\|repli}`                                     | vide                                                           | Le texte dessiné. Sa largeur est mesurée sur le texte                                                                                     |
| `texture`   | `icon` obligatoire, `rectangle` facultatif | chemin de texture, `namespace:path`                                        | aucun                                                          | L'image dessinée. Une icône sans texture est consignée et ignorée. Un rectangle avec une texture dessine l'image à la place de sa couleur |
| `item`      | `item` obligatoire                         | id d'objet                                                                 | aucun                                                          | L'objet dessiné. Une partie sans objet est consignée et ignorée                                                                           |
| `value`     | `bar`                                      | nombre, ou `{name}` pour un nombre synchronisé                             | `0`                                                            | Le remplissage de la barre, par rapport à `max`                                                                                           |
| `max`       | `bar`                                      | nombre, ou `{name}` pour un nombre synchronisé                             | `100`                                                          | La valeur qui remplit la barre                                                                                                            |
| `color`     | `bar`, `rectangle`, `line`                 | couleur hexadécimale                                                       | `#FFFFFF`                                                      | Le remplissage d'une barre, la couleur d'un rectangle ou d'une ligne                                                                      |
| `back`      | `bar`                                      | couleur hexadécimale                                                       | `#000000`                                                      | Le fond derrière une barre                                                                                                                |
| `from`      | `gradient`                                 | couleur hexadécimale                                                       | `#FFFFFF`                                                      | La couleur de départ d'un dégradé                                                                                                         |
| `to`        | `gradient` ; `line` obligatoire            | couleur hexadécimale pour un dégradé ; `[x, y]` pour une ligne             | `#000000` pour un dégradé                                      | Pour une ligne, le point d'arrivée, relatif à la place de la partie                                                                       |
| `direction` | `gradient`                                 | `vertical` ou `horizontal`                                                 | `vertical`                                                     | Le sens du dégradé. Toute autre valeur se lit comme `vertical`                                                                            |
| `width`     | toute partie sauf `text`                   | nombre entier de pixels                                                    | barre `80` ; icône, objet, rectangle, dégradé `16` ; ligne `1` | La largeur de la partie                                                                                                                   |
| `height`    | toute partie sauf `text` et `line`         | nombre entier de pixels                                                    | barre `8` ; autres `16`                                        | La hauteur de la partie                                                                                                                   |

Une couleur hexadécimale s'écrit comme partout ailleurs dans une définition, avec ou sans `#` au début.

### Événements client

`assets/<namespace>/scripts/client/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Un événement client s'exécute sur le client. Chaque entrée nomme un type d'événement et au moins une action : afficher ou masquer des éléments du HUD, jouer un son, ajouter une ligne de débogage, changer la couleur de surbrillance d'un bloc, ou lancer un script. Une entrée sans aucune de ces actions est consignée et ignorée. Un événement client n'a ni `runs` ni `cooldown`, et n'envoie rien au serveur de lui-même : pour un appui, utilisez une touche, et pour un message, le `rdpl.send` d'un script.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| Type              | Se déclenche                                                                                                                                                  |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Une fois, au premier tick client après le lancement du jeu. Il n'a pas de joueur, donc une entrée avec `when` ne s'exécute jamais                             |
| `client_login`    | À chaque fois que le client rejoint un monde                                                                                                                  |
| `client_logout`   | Quand le client quitte un monde. Il n'a pas de joueur, donc une entrée avec `when` ne s'exécute jamais                                                        |
| `client_tick`     | Toutes les `every` ticks client, pour le joueur. `every` vaut `20` par défaut et doit être au moins `1`                                                       |
| `debug_text`      | À chaque construction de l'écran F3, pendant que les infos de débogage s'affichent. Sa `line` s'ajoute à gauche, ou à droite avec `side`                      |
| `block_highlight` | À chaque fois que le contour d'un bloc est sur le point d'être dessiné. L'entrée dessine une boîte de sa `color` à son `alpha`, à la place du contour vanilla |
| `tooltip`         | À chaque construction d'une info-bulle d'objet, après les lignes propres au pack. Seul son script tourne                                                      |
| `screen_open`     | Avant l'ouverture d'un écran, jamais pour un écran qui se ferme. `"cancel"` empêche l'écran de s'ouvrir                                                       |
| `key_press`       | Quand la touche d'un fichier de touches est pressée, telle que le serveur l'entend. L'entrée nomme la touche dans `key`                                       |
| `client_event`    | Quand un événement Forge de la classe indiquée dans `class` est posté côté client, pendant qu'un joueur est présent                                           |

`hud_draw` n'est pas un type à part : c'est une partie de script d'un fichier HUD, voir [Scripts HUD](#scripts-hud). `screen_close` est refusé au chargement avec `not available on this version yet`.

Un événement client accepte un `filter` avec `dimension`, `item` pour `tooltip`, et `block` et `item` pour `block_highlight`. `every` ne compte que pour `client_tick` ; sur tout autre type, il est consigné et ignoré.

Clés d'événement client :

| Clé          | Requis                        | Valeur                               | Défaut    | Rôle                                                                                                                             |
| ------------ | ----------------------------- | ------------------------------------ | --------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non                           | liste de chaînes                     | aucun     | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents                                      |
| `event`      | oui                           | un des types ci-dessus               | aucun     | Le type d'événement. Un type inconnu ou absent est consigné et l'entrée ignorée                                                  |
| `every`      | non                           | entier de ticks, au moins 1          | `20`      | Ticks client entre deux exécutions, pour `client_tick` seulement                                                                 |
| `filter`     | non                           | objet                                | tous      | Les clés de filtre ci-dessus                                                                                                     |
| `when`       | non                           | objet                                | aucun     | Conditions que le client peut tester. Une clé qu'il ne peut pas lire refuse l'entrée, et le journal nomme la clé (voir plus bas) |
| `show`       | non                           | liste d'identifiants de fichiers HUD | aucun     | Réaffiche ces éléments du HUD, comme `mypack:mana`                                                                               |
| `hide`       | non                           | liste d'identifiants de fichiers HUD | aucun     | Masque ces éléments jusqu'à ce qu'un `show` pour le même identifiant s'exécute                                                   |
| `sound`      | non                           | id d'événement sonore                | aucun     | Joue ce son. Un id non enregistré est consigné une fois et ne joue rien                                                          |
| `volume`     | non                           | nombre                               | `1.0`     | Le volume du son                                                                                                                 |
| `pitch`      | non                           | nombre                               | `1.0`     | La hauteur du son                                                                                                                |
| `line`       | obligatoire pour `debug_text` | texte avec des marqueurs `{name}`    | aucun     | La ligne F3 ajoutée. Permise seulement sur `debug_text`, et obligatoire là                                                       |
| `side`       | non                           | `left` ou `right`                    | `left`    | La colonne F3 où va la ligne. Seulement pour `debug_text`                                                                        |
| `color`      | non                           | couleur hexadécimale                 | `#000000` | La couleur de la boîte. Seulement pour `block_highlight`                                                                         |
| `alpha`      | non                           | nombre de 0 à 1                      | `0.4`     | Le niveau de transparence de la boîte. Seulement pour `block_highlight`                                                          |
| `script`     | non                           | texte                                | aucun     | JavaScript en ligne à exécuter, voir [Scripts client](#scripts-client). Pas avec `scriptFile`                                    |
| `scriptFile` | non                           | chemin                               | aucun     | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                                    |
| `key`        | `key_press` obligatoire       | id de touche                         | aucun     | La touche écoutée par l'entrée, comme `mypack:board`. Seulement pour `key_press`                                                 |
| `class`      | `client_event` obligatoire    | texte                                | aucun     | Le nom complet de la classe d'événement à écouter, comme dans un `mod_event`. Seulement pour `client_event`                      |
| `bus`        | non                           | `forge`, `terrain_gen` ou `ore_gen`  | `forge`   | Le bus d'événements sur lequel la classe est postée. Seulement pour `client_event`                                               |
| `subclasses` | non                           | booléen                              | `false`   | `true` fait aussi tourner l'entrée pour chaque classe d'événement qui hérite de `class`. Seulement pour `client_event`           |

Chaque clé `when` que le client ne peut pas lire rend l'entrée refusée, et le journal nomme la clé : `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, et les clés d'équipe, de score et de régime. Une telle entrée est consignée ainsi : `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Les autres clés `when` s'utilisent comme sur le serveur. Une entrée dont le `when` contient un `script` est aussi refusée : `a client event cannot use a when script, ignoring the entry`.

#### Scripts client

Une entrée client avec `script` ou `scriptFile` l'exécute sur le thread client à chaque fois que l'événement se déclenche, après que le `filter` et le `when` de l'entrée sont passés. Le script reçoit l'objet [rdpl du client](#lobjet-rdpl-du-client), `player` (aussi `null` là où c'est indiqué) et les valeurs de son type :

| Type                                                           | Le script reçoit aussi                                                                                                                                                         | Un résultat `"cancel"`                                                             |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Rien de plus. `client_start` et `client_logout` n'ont pas de joueur, donc `player` vaut `null`                                                                                 | Ignore le `show`, le `hide` et le `sound` propres à l'entrée                       |
| `tooltip`                                                      | `item` (la pile), `lines` (les lignes de l'info-bulle, sous forme de liste que le script modifie sur place), `advanced` (vrai avec F3+H activé). `filter.item` choisit l'objet | Rien                                                                               |
| `screen_open`                                                  | `screen` (le nom simple de la classe du nouvel écran, comme `GuiInventory`) et `title` (le nom du conteneur pour un écran de conteneur, sinon vide)                            | L'écran ne s'ouvre pas, et les entrées suivantes ne tournent pas                   |
| `key_press`                                                    | `key` (l'id de la touche)                                                                                                                                                      | Ignore le `show`, le `hide` et le `sound` propres à l'entrée                       |
| `debug_text`                                                   | `left` et `right`, les listes de lignes que le pack ajoute aux colonnes F3. Elles ne contiennent que les lignes du pack, les lignes `line` en premier, y compris avec BetterF3 | Rien                                                                               |
| `block_highlight`                                              | `pos` et `state` du bloc regardé                                                                                                                                               | Masque la boîte. Sans cela, la boîte que l'entrée dessinerait de toute façon reste |
| `client_event`                                                 | `event`, l'objet événement. L'entrée est ignorée tant qu'il n'y a pas de joueur                                                                                                | Annule l'événement quand il peut l'être                                            |

Un script d'une entrée avec `show`, `hide` ou `sound` tourne en premier, et ces actions suivent, sauf s'il a renvoyé `"cancel"`.

#### Scripts HUD

Une partie de type `script` d'un fichier HUD se dessine avec du code. Le `show` de la rangée décide toujours si elle s'affiche, et une partie `script` ne prend aucune place dans la rangée.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Une partie `script` prend `script` ou `scriptFile`. Une entrée `hud_draw` dans `scripts/client` est refusée au chargement. Le script reçoit `width` et `height` (la taille de l'écran) et `draw`, qui ne fonctionne que pendant cette exécution et provoque une erreur de script après elle :

| Appel                                                    | Ce qu'il dessine                                                        |
| -------------------------------------------------------- | ----------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Le texte à cet endroit, dans une couleur hexadécimale                   |
| `draw.bar(x, y, width, height, value, max, color, back)` | Une barre remplie de `value` sur `max` dans `color`, sur un fond `back` |
| `draw.icon(texture, x, y, width, height)`                | L'image d'un chemin de texture, `namespace:path`                        |
| `draw.item(item, x, y)`                                  | L'objet de cet id, 16 pixels                                            |
| `draw.rect(x, y, width, height, color, alpha)`           | Un rectangle plein, avec `alpha` de 0 à 1                               |

Les appels se font dans l'ordre, donc un appel ultérieur dessine par-dessus un précédent. `x` et `y` sont des pixels depuis le coin haut gauche de l'écran, et non depuis l'`anchor` du fichier.

### Scripts de registre

`<namespace>/scripts/registries/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Un script de registre ajoute des objets à un registre du jeu pendant son chargement, ce qu'un pack ne peut pas faire autrement. Il demande que la catégorie `content` ait `load` activé et `vanillaClients` désactivé, comme pour les blocs et les objets.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| Clé          | Requis        | Valeur           | Défaut | Rôle                                                                                                                     |
| ------------ | ------------- | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | non           | liste de chaînes | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition |
| `registry`   | oui           | nom de registre  | aucun  | Le registre auquel ajouter, nommé comme le nomme Forge, comme `minecraft:items` ou `minecraft:blocks`                    |
| `script`     | l'un des deux | texte            | aucun  | JavaScript inline à exécuter                                                                                             |
| `scriptFile` | l'un des deux | chemin           | aucun  | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                            |

Le script s'exécute une fois, quand ce registre s'ouvre à l'enregistrement, après que chaque mod a enregistré ses propres objets. Il reçoit deux valeurs :

- `registry` n'a qu'une méthode, `register(name, object)`, qui ajoute `object` sous `name`.
- `java(className)` renvoie une classe Java par son nom complet, pour que le script puisse construire l'objet. Tous les types de script le reçoivent, pas seulement les scripts de registre. Une classe qui n'existe pas fait échouer le script avec `The class <name> was not found`.

Le script ne reçoit pas `rdpl`, car aucun monde n'existe encore.

`register` consigne un message et n'enregistre pas l'objet, et le script continue, dans les cas suivants :

- L'objet n'est pas du type que contient le registre : `is not a <type>, not registering it`.
- Le nom n'est pas dans l'espace de noms du pack : `is not in the pack namespace <namespace>, not registering it`.
- Le nom est déjà pris : `is already registered in <registry>, skipping it`.
- Le registre lui-même rejette l'objet : `could not be registered`.

Une réussite consigne `Script <name> registered <id> in <registry>`.

L'entrée elle-même est consignée et ignorée dans les cas suivants :

- `registry` manque : `needs a registry`.
- Elle n'a pas de script : `needs script or scriptFile`.
- Aucun mod ne fournit le registre : `no mod provides the registry '<name>', ignoring it`.

Un script de registre qui échoue ou dépasse la limite de temps est désactivé jusqu'au prochain rechargement. Un objet enregistré ainsi n'a que ce que le script lui a donné : un bloc ou un objet a toujours besoin de son propre modèle, de sa texture et de ses entrées de lang.

### Scripts dans toute définition

Beaucoup de définitions acceptent un script à côté de leur clé de fonction, avec les mêmes quatre clés de script à chaque fois :

- `script` : le script sous forme de texte, écrit en ligne.
- `scriptFile` : le chemin d'un fichier `.js` sous `scripts/`, comme `"scriptFile": "scripts/greet.js"`. Donnez `script` ou `scriptFile`, pas les deux.
- `args` : un objet de valeurs que le script lit comme `args`. Un même script peut servir à plusieurs entrées, chacune avec ses propres valeurs.
- `include` : une liste de chemins `.js` exécutés d'abord, dans la même portée, si bien que leurs fonctions sont là pour le script. Un fichier manquant journalise `Script <id> not found` une seule fois.

Les clés se présentent sous deux formes. Dans la forme objet, une clé qui accepte un identifiant de fonction accepte aussi un objet contenant `runs` et les clés de script :

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

Dans la forme à plat, l'objet porte déjà sa clé de fonction, `runs` (pour l'expiration d'une porte, `function`), et les quatre clés de script se trouvent à côté dans ce même objet :

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Emplacement                   | Clés                                                | Forme  |
| ----------------------------- | --------------------------------------------------- | ------ |
| Dialogue                      | `opens`, `closes`                                   | Objet  |
| Ordre de travail              | `wins`                                              | Objet  |
| Réglages de modèle de monde   | `pregenRuns`, `resetRuns`                           | Objet  |
| Raid                          | `starts`, `onWave`, `wins`, `loses`                 | Objet  |
| Équipe                        | `leadRuns`                                          | Objet  |
| Résultat de jeu de plateau    | `wins`, `loses`, `draws`                            | Objet  |
| Paquet, une entrée par carte  | `runs`                                              | Objet  |
| Exposition                    | `onClear`, et `onEnter` d'un niveau                 | Objet  |
| Réaction de fluide            | `function`                                          | Objet  |
| Règle de zone                 | `enter`, `leave`                                    | Objet  |
| Feu d'artifice                | `detonate`                                          | Objet  |
| Fichier de rang de mob        | `runs`                                              | À plat |
| Fichier de règle de dégâts    | `runs`                                              | À plat |
| Fichier d'échange de spawn    | `runs`                                              | À plat |
| Fichier de planning           | `runs`                                              | À plat |
| Palier de variété alimentaire | `runs`                                              | À plat |
| Entrée de phase d'entité      | `runs` et `leaveRuns`, un seul script pour les deux | À plat |
| Carte                         | `runs`                                              | À plat |
| Réponse de dialogue           | `runs`                                              | À plat |
| Règle de butin de bloc        | `runs`                                              | À plat |
| Entrée de butin de mob        | `runs`                                              | À plat |
| Expiration de porte           | `function`, dans `onExpire`                         | À plat |
| Commande de pack              | `runs`                                              | À plat |

Quand une fonction et un script sont tous deux donnés, la fonction s'exécute d'abord, puis le script. Une carte, une réponse de dialogue et une expiration de porte font exception : là, le script s'exécute d'abord, et quand il renvoie `"cancel"`, la fonction ne s'exécute pas.

Le `when` d'une carte, d'une porte, d'une zone, d'une règle de craft, d'un départ ou d'une réponse de dialogue, d'une règle de butin de bloc, d'un butin de mob ou d'un butin de joueur accepte aussi un membre `script`, à côté de ses clés JSON. Le script renvoie vrai ou faux, et la condition ne tient que lorsqu'il renvoie vrai. Pour un butin de mob, `when` juge le mob, que le script voit comme `entity`.

Un script qui renvoie `"cancel"` annule l'événement là où son déclencheur peut être annulé : une règle de dégâts (aucun dégât), une expiration de porte (le joueur reste pour le reste de ce séjour), une carte, une réponse de dialogue (refusée, et le nœud est redessiné), un script de butin de bloc ou de mob (les drops sont effacés), et une règle de craft (le craft est refusé).

Un script en échec compte comme aucun changement, si bien qu'un script cassé ne fait jamais échouer la définition qui l'entoure. Chaque échec journalise une erreur avec la trace de pile du script, jusqu'à la `errorLogLimit` réglée dans la configuration du mod ; au-delà, les erreurs du script ne sont plus journalisées jusqu'au prochain rechargement. Un rechargement vide ensemble `memory`, les fonctions planifiées et les scripts compilés.

### Où vont les fichiers de script

Tout ce qui concerne les scripts se trouve dans le dossier `scripts/` du pack. Les entrées d'événement vont dans `scripts/events/`. Un fichier `.js` peut se trouver n'importe où sous `scripts/`, et il est désigné par son chemin dans le pack : ainsi `"scriptFile": "scripts/trophy_altar.js"` lit `<namespace>/scripts/trophy_altar.js`. Un objet nomme son script de la même façon, avec `script` ou `scriptFile` (voir [Objets](03-blocks-and-items-2.md#objets)), et une commande de pack aussi (voir [Commandes de pack](11-reference.md#commandes-de-pack)).

Un script d'objet s'exécute sur le serveur quand un joueur fait un clic droit avec l'objet. Il reçoit `rdpl`, `item` (la pile dans la main qui a cliqué), `hand` (le texte `MAIN_HAND` ou `OFF_HAND`), `player`, `pos` (le bloc cliqué, ou le bloc où se tient le joueur pour un clic dans les airs) et `facing` (la face cliquée, ou la direction où regarde le joueur pour un clic dans les airs, sous forme de texte comme `north` ou `up`). Un résultat `"cancel"` saute seulement le `cooldown` de l'objet. Le clic droit a tout de même lieu.

Un script de commande reçoit `rdpl`, `sender` (voir [Commandes de pack](11-reference.md#commandes-de-pack) pour ses méthodes) et une variable par argument.

Les entrées de script client vont dans `scripts/client/`, et leurs fichiers `.js` se trouvent sous `scripts/` comme les autres, désignés par `scriptFile` de la même façon. Elles sont lues par le client, et non par le serveur, et font partie des [Événements client](#événements-client). Un fichier HUD peut aussi nommer un script pour une partie, voir [Scripts HUD](#scripts-hud). F3+T les recharge : il réanalyse les packs, vide les scripts compilés, les compteurs d'échecs, la `memory()` du client et les fonctions planifiées, puis relit les fichiers.

### L'objet rdpl

Un script atteint le jeu par `rdpl`. Ses membres :

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membre                                                           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | Le joueur, ou `null` quand l'événement n'en a pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `level`                                                          | Le monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `runCommand(command)`                                            | Exécute une commande au nom du joueur, ou au point d'apparition du monde s'il n'y a pas de joueur, au niveau de permission `scriptLevel` défini dans la configuration (2 par défaut). Renvoie vrai en cas de succès                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `give(item, count)`                                              | Donne au joueur un nombre d'un objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `actionbar(text)`                                                | Affiche un texte dans la barre d'action du joueur. Ne fait rien sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown(item, time)`                                           | Met l'objet en recharge pour le joueur, pendant ce temps : un nombre de ticks, ou un texte comme `"500ms"` ou `"1.5s"` (voir `schedule`). Ne fait rien sans joueur. Un objet inconnu, ou un temps qui n'est ni un nombre ni un tel texte, lève une erreur de script, avec ou sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `card(id, "key=value", ...)`                                     | Déclenche une carte avec les arguments donnés. Renvoie faux pour un identifiant de carte inconnu ou sans joueur, vrai sinon. Un argument qui n'est pas `key=value` est ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `schedule(time, function)`                                       | Exécute la fonction après ce temps, et jamais moins d'un tick plus tard. Le temps est un nombre de ticks, ou un texte d'un nombre suivi de `ms` ou `s`, comme `"500ms"` ou `"0.3s"`, qui peut être décimal. Un texte compte 20 ticks par seconde et arrondit au supérieur, donc `"3s"` vaut 60 ticks, `"500ms"` vaut 10, `"0.3s"` vaut 6 et `"1ms"` vaut 1. Tout autre texte, comme `"junk"`, est une erreur de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, et rien n'est planifié. 1000 fonctions au plus attendent à la fois, et les suivantes sont écartées. Un rechargement ou le déchargement de la Surface vide la file. Une fonction planifiée par un événement avec joueur est écartée si ce joueur est hors ligne à l'échéance                                                                                                                                                        |
| `data()`, `data(player)`, `teamData(name)`                       | Un stockage sauvegardé avec `get`, `set`, `has` et `remove`. Contient du texte, des nombres, des booléens, des objets, des tableaux, des piles d'objets et des composés NBT, et est gardé dans la sauvegarde du monde. `data()` est celui du monde, `data(player)` celui du joueur, `teamData(name)` celui d'une équipe. `data()` et `teamData` renvoient `null` quand le monde n'a pas de stockage, et `data(player)` lève une erreur de script quand il n'y a pas de joueur. `get` renvoie un objet ou un tableau sous forme de copie neuve, donc modifiez-le puis appelez `set` à nouveau pour garder le changement ; une pile revient comme pile d'objet. `set` lève une erreur de script, nomme la clé et garde l'ancienne valeur quand la valeur contient une fonction ou tout autre objet Java, un objet avec la clé `rdpl_type`, un objet qui se contient lui-même, plus de 16 niveaux d'imbrication, ou plus de 64 Ko une fois sauvegardé. Un nombre est sauvegardé comme nombre, jamais comme octet |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Fabrique une pile d'objets à partir d'un id comme `minecraft:diamond` et d'un nombre, avec une valeur de métadonnée en troisième argument, ou à partir d'un composé que `save()` d'une pile a renvoyé. Un objet inconnu, un nombre inférieur à 1 ou un composé sauvegardé vide lève une erreur de script. La pile a toutes les méthodes d'une pile d'objet, et son propre `save()` renvoie son composé NBT, que `stack(saved)` transforme à nouveau en la même pile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `clearData(scope)`                                               | Vide un stockage sauvegardé. La portée est `"world"`, `"player"` pour le joueur pour qui le script tourne, ou `"team:<name>"`. Toute autre portée lève une erreur de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `sync(name, value)`                                              | Définit une valeur synchronisée pour le joueur, ou pour le monde quand l'événement n'a pas de joueur. La valeur est un texte, un nombre ou vrai/faux. Renvoie vrai quand elle est définie, et faux quand les règles la refusent, ce que le journal indique. Toute autre valeur lève une erreur de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncTo(player, name, value)`                                    | La même chose pour un autre joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `syncAll(name, value)`                                           | La même chose pour le monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `unsync(name)`                                                   | Supprime la valeur du joueur, ou celle du monde quand l'événement n'a pas de joueur. Renvoie vrai quand il y en avait une                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unsyncFor(player, name)`                                        | Identique à `unsync`, pour un autre joueur. Renvoie vrai quand il y avait une valeur à retirer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `unsyncAll(name)`                                                | Identique à `unsync`, pour le monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncedFor(player, name)`                                        | Identique à `synced`, pour un autre joueur : sa propre valeur, puis celle de son équipe, puis celle du monde, puis la valeur par défaut. Renvoie `null` quand aucune n'est définie                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `synced(name)`                                                   | La valeur que donne une lecture : celle du joueur, puis celle de son équipe, puis celle du monde, puis la valeur par défaut. Quand l'événement n'a pas de joueur, celle du monde, puis la valeur par défaut. Renvoie `null` quand aucune n'est définie                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Vérifie, ajoute ou retire une étape : une étape GameStages ou un tag sur le joueur, selon le fournisseur de stages du pack (voir [Options du pack](02-how-packs-work.md#options-de-pack)). Sans joueur, `hasStage` renvoie faux et les deux autres ne font rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `score(objective)`, `setScore(objective, value)`                 | Lit ou fixe le score du joueur sur un objectif du tableau des scores. Sans joueur, `score` renvoie 0 et `setScore` ne fait rien. `setScore` lève une erreur de script pour un objectif inconnu, avec ou sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `team()`                                                         | Le nom de l'équipe du joueur, ou une chaîne vide quand il n'en a pas ou qu'il n'y a pas de joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `joinTeam(name)`                                                 | Place le joueur dans l'équipe de ce nom définie par un pack, comme le fait une adhésion normale, si bien que les cartes `team_joined` et `team_left` et les événements `team_join` et `team_leave` se déclenchent. Renvoie faux pour un nom qu'aucun pack ne définit ou quand il n'y a pas de joueur, vrai sinon                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `teamScore(objective)`                                           | Le score de l'équipe du joueur sur un objectif du tableau des scores. Renvoie 0 pour un objectif inconnu, un joueur sans équipe ou l'absence de joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `addScore(objective, points)`                                    | Crédite des points au joueur sur un objectif de score du fichier `scores` d'un pack, comme le font un meurtre ou une carte, si bien que `individuals`, `teamTotals`, `ends` et les dimensions de la règle s'appliquent et qu'une manche qui atteint son score se termine. Ne fait rien pour un objectif qu'aucun pack ne note, une fois la manche finie, ou sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `roundRunning()`                                                 | Vrai pendant une manche qui se termine et verrouille ses équipes ; faux entre deux manches et quand aucune manche ne le fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rank(entity)`                                                   | La clé du rang de mob que l'entité a tiré, comme `mypack:elite`, ou une chaîne vide quand elle n'en a pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dialog(id)`                                                     | Ouvre le dialogue de cet identifiant pour le joueur, sans locuteur. Renvoie faux pour un identifiant de dialogue inconnu ou quand il n'y a pas de joueur, vrai sinon                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `run(kind, id, args)`                                            | Lance une carte, un dialogue, une porte, une commande, une manche ou une zone pour le joueur. `args` est un objet de paires `key` et `value` que reçoit une carte ; les autres types l'ignorent. Renvoie faux, et journalise pourquoi, quand le pack ne garde pas cet identifiant ou qu'un joueur est nécessaire et manque. Tout autre type journalise `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `loot(table)`                                                    | Tire la table de butin de cet identifiant, comme `minecraft:chests/simple_dungeon`, à la position du joueur (le point d'apparition du monde sans joueur), et renvoie les piles sous forme de liste                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `def(kind, id)`                                                  | Le JSON chargé d'une définition de ce type, comme `cards` ou `dialogs`, en lecture seule. L'objet est figé : modifiez une copie. Donne `undefined`, et journalise pourquoi, pour un type inconnu, un fichier absent ou invalide, ou quand aucun script ne tourne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `emit(name, values)`                                             | Déclenche l'événement de script `pack:<name>` pour les entrées de `scripts/events` qui le nomment, avec `values` comme liaisons. Renvoie vrai quand l'une d'elles annule, faux sinon                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `isDisabled(itemId)`                                             | Vrai quand [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés) désactive l'objet dans la dimension où tourne le script. Prend un identifiant comme `minecraft:wool` ou `minecraft:wool:5` ; un identifiant qu'aucun objet n'a est consigné et donne faux                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hearts()`                                                       | Le nombre de cœurs du joueur d'après les règles de cœurs, comme `10` ; `0` sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `grantHearts(id)`                                                | Accorde au joueur la récompense ou la perte de cœurs de cet `id`, sans tenir compte de son `when`. Vrai quand elle est accordée, faux quand il n'existe pas d'entrée de ce nom, qu'elle est une entrée `while_met` ou que sa limite est atteinte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `gate(name)`                                                     | Le passage portant cette clé ou ce nom de fichier, ou une erreur de script s'il n'existe pas. Son `open()` est vrai quand le passage laisse entrer le joueur de l'événement ; `grant(player)` l'ouvre pour un joueur et `revoke(player)` le referme, comme `/rdplserver gate grant` et `revoke`. `grant` renvoie faux pour un passage d'équipe quand le joueur n'a pas d'équipe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hasAdvancement(id)`                                             | Vrai quand le joueur a obtenu le progrès                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight(player)`                                                 | Le poids porté par le joueur selon la règle des poids d'objets, tel que la barre de poids le compte. 0 quand aucun poids n'est défini, ou pour un joueur que la règle ne compte pas, comme un joueur en créatif sauf si `creative` est défini                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `weightLimit(player)`                                            | La limite de poids du joueur, bonus compris. 0 quand aucun poids n'est défini                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scan(player, match)`                                      | Compte les objets correspondants dans l'inventaire du joueur et dans les boîtes de shulker qu'il contient. `match` est un id d'objet, une forme `#`, ou une fonction qui reçoit chaque pile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.scanAt(x, y, z, match)`                                   | Le même décompte, pour le bloc de conteneur à cette position. 0 dans une zone protégée où le joueur ne peut pas construire, quand `respectClaims` est activé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.capability(x, y, z, type)`                                | Renvoie le gestionnaire du bloc à cette position pour `type`, soit `"items"`, `"fluids"` ou `"energy"`. Il demande d'abord au bloc sans face, puis à chacune des six faces. `"items"` accepte aussi tout bloc d'inventaire simple. Renvoie `null` quand le bloc n'est pas chargé, n'a pas ce gestionnaire, est dans une zone protégée où le joueur ne peut pas construire quand `respectClaims` est activé, ou quand `type` est autre chose                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.scanAt(who, match)`                                       | Le même décompte, pour le stockage d'objets d'une entité. `who` est l'entité ou son UUID sous forme de texte. Renvoie 0 quand l'entité n'est pas chargée ou n'a pas de stockage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.capability(who, type)`                                    | Comme la forme par position, pour le stockage d'une entité : `who` est l'entité ou son UUID sous forme de texte, et `type` vaut `"items"`, `"fluids"` ou `"energy"`. Renvoie `null` quand l'entité n'est pas chargée ou n'a pas de stockage de ce type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.biome(x, y, z)`                                           | L'identifiant du biome à cette position, comme `minecraft:plains`. Renvoie `null` quand la position n'est pas chargée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.caveRegion(x, y, z)`                                      | La clé de la région de grotte à cette position, comme `mypack:crystal`. Renvoie `null` hors de toute région de grotte ou quand la position n'est pas chargée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.nearest(kind, x, y, z)`                                   | La structure la plus proche de ce genre, sous forme d'objet avec `x`, `y` et `z`, ou `null`. `kind` est le nom d'une structure que RDPL a placée, les mêmes noms qu'accepte `/rdpl goto`. Elle ne lit que les emplacements que RDPL a déjà enregistrés, donc elle ne cherche jamais dans le monde ; les structures vanilla se trouvent avec `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.inStructure(x, y, z, id)`                                 | Vrai quand la position est à l'intérieur de la structure, ou à moins de 32 blocs d'une structure placée. `id` est un nom de structure vanilla ou un nom de structure placée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.dimension()`                                              | Une vue en lecture seule des traits de dimension du monde, avec `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (les noms des environnements actifs) et `season` (le nom de la saison, ou `null`). Une dimension sans définition donne les valeurs vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `playIntro()`                                                    | Joue l'intro du monde pour le joueur, avec les fichiers dont `when` et `requires` valent pour lui, même un fichier `once` qu'il a déjà vu. Renvoie vrai quand elle démarre. Faux sans joueur, quand le joueur lit déjà une intro, sur un client vanilla, ou quand aucun fichier ne s'applique                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environment(dimension)`                                         | Les noms des environnements actifs de l'identifiant de dimension, comme `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `season(dimension)`                                              | Le nom de la saison en cours de l'identifiant de dimension, ou `null` quand elle n'a pas de saisons                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.placeStructure(template, x, y, z)`                        | Place un modèle de structure à la position. Renvoie faux quand il n'existe pas de tel modèle, ou, avec `respectClaims` activé, quand une partie de celui-ci se trouve dans une zone protégée où le joueur ne peut pas construire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.summon(id, x, y, z, nbt)`                                 | Fait apparaître une entité à la position, avec du NBT facultatif. Un NBT incorrect lève une erreur de script (`Bad entity NBT`), et l'appel renvoie faux quand l'entité ne peut pas être créée ou, avec `respectClaims` activé, quand la position est dans une zone protégée où le joueur ne peut pas construire. Avec un NBT vide, un mob reçoit aussi la même mise en place initiale qu'une apparition naturelle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

#### L'objet rdpl du client

Un script client reçoit un `rdpl` plus réduit. Les membres serveur `data`, `runCommand`, `give`, `summon` et `sync`, et le reste du tableau ci-dessus, n'existent pas là, et en appeler un est une erreur de script qui le nomme.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Membre                              | Rôle                                                                                                                                                                                    |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Le joueur du client et son monde, en lecture seule. `player` vaut `null` pour `client_start` et `client_logout`                                                                         |
| `synced(name)`                      | La valeur synchronisée envoyée à ce client par le serveur, ou `null` quand aucune n'est définie                                                                                         |
| `memory()`                          | Une table gardée pour tout le client, partagée par tous les scripts client. Un rechargement et la sortie d'un monde la vident                                                           |
| `keyDown(key)`                      | Vrai tant que cette touche est maintenue, par le nom qu'utilise un fichier de touches, comme `key.keyboard.left.shift`. Un nom inconnu donne faux                                       |
| `actionbar(text)`                   | Affiche un texte dans la barre d'action                                                                                                                                                 |
| `toast(title, text)`                | Affiche une notification avec ce titre et ce texte                                                                                                                                      |
| `sound(id)`                         | Joue l'événement sonore à plein volume et hauteur normale. Un id non enregistré est consigné et ne joue rien                                                                            |
| `send(name, values)`                | Envoie un message au serveur, voir [Messages d'un client](#messages-dun-client)                                                                                                         |
| `schedule(ticks, function)`         | Exécute la fonction après ce nombre de ticks client, et jamais moins de 1. Accepte les mêmes temps que le `schedule` du serveur. Un rechargement et la sortie d'un monde vident la file |
| `implement(interfaceName, methods)` | Le même que côté serveur, pour une classe Java qui attend un écouteur. L'appel tourne sur le thread client, sous la limite de 5 ms                                                      |

`java(className)` existe aussi, comme côté serveur. Les appels de dessin ne sont pas sur `rdpl` : un script HUD les reçoit sous `draw`, voir [Scripts HUD](#scripts-hud).

### Ce qu'un script peut atteindre

Tout script reçoit `java(className)` : un script d'événement, un script d'objet, un script de fonction lancé par une commande, une fonction planifiée, un script de registre et un script `calls`. Il renvoie la classe portant ce nom complet, comme `net.minecraft.item.ItemFood`, pour que le script puisse appeler ses méthodes statiques ou construire un objet avec `new`. N'importe quelle classe du classpath du jeu peut être demandée ainsi, sans liste d'autorisation, et aucune classe n'est refusée, `java.lang.Runtime` et les objets de réflexion compris. Si la classe n'est pas encore chargée, l'appel la charge et l'initialise. Un nom qui n'est pas une classe échoue avec `The class <name> was not found`. Une classe qui a besoin d'une classe absente de ce côté, comme un serveur qui utilise une classe dont les méthodes nomment des types client seulement, échoue avec `The class <name> cannot be used on this side`, en nommant la classe manquante, et le serveur continue de tourner. `Packages` n'existe dans aucun script.

`rdpl.implement(interfaceName, methods)` renvoie un objet Java qui implémente l'interface portant ce nom complet, pour qu'un script puisse donner un écouteur à une classe Java qui en attend un. `methods` est un objet dont les propriétés de fonction sont les méthodes de l'interface, comme `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Un appel dans l'objet exécute la fonction correspondante sur le thread du serveur, sous la même limite de temps et le même budget de ticks que toute autre exécution de script. Les arguments arrivent à la fonction comme valeurs de script, et son résultat est converti au type de retour de la méthode. Une méthode que l'objet n'a pas exécute la méthode par défaut de l'interface quand elle en a une, et sinon renvoie la valeur zéro de son type de retour (0, false ou null) et écrit une ligne dans le journal. `equals`, `hashCode` et `toString` agissent sur l'objet lui-même. Un appel depuis un thread autre que le thread du serveur ne lance pas le script, renvoie la valeur zéro et écrit une ligne dans le journal. Une fonction qui lève une erreur est journalisée comme tout échec de script, et l'appel renvoie la valeur zéro.

### Limites

- Une exécution s'arrête après 50 ms. L'erreur du journal nomme le script. Le moteur vérifie l'horloge toutes les 10000 instructions, donc une exécution peut dépasser un peu la limite.
- Un `try`/`catch` ne peut pas garder une exécution en vie au-delà de cette limite.
- Les erreurs sont consignées avec le chemin du script dans le pack. Elles ne font jamais planter le jeu.
- `every` et les filtres sont vérifiés avant qu'un script ne s'exécute, si bien que les événements qui ne correspondent pas ne coûtent presque rien.
- Les scripts sont compilés une fois et gardés en cache jusqu'à `/rdplserver reload`.
- Un script client s'arrête après 5 ms par exécution. Il n'a aucun réglage pour cela, et la même vérification d'horloge toutes les 10000 instructions s'applique, donc il peut dépasser un peu la limite.
- Un script qui échoue ou dépasse la limite de temps trois fois de suite est désactivé jusqu'au prochain rechargement. Une exécution réussie remet le compte à zéro, et les échecs comptent contre le script : un script `tooltip` qui échoue à chaque survol est donc désactivé après trois survols. Côté serveur, `disableOnError` décide quels types font cela.
- Un script client désactivé, ou en échec, est seulement consigné dans `logs/rdpl.log` du dossier de lancement du client. Personne n'est prévenu dans le chat.
- Un message envoyé avec `rdpl.send` fait au plus 2048 octets de JSON, sous un nom d'au plus 96 caractères, et le serveur en accepte un par joueur tous les `every` ticks. Voir [Messages d'un client](#messages-dun-client).

### Réglages des scripts

*scripts*

Ils se trouvent dans la catégorie `scripts` de la configuration, et `scriptLevel` dans `commands`. `commandLevels` n'est pas dans la configuration : il va dans les `settings` d'un [modèle de monde](06-the-world-1.md#modèles-de-monde).

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| Clé                     | Valeur                                 | Défaut  | Ce que cela fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | liste de types d'événements, ou `none` | vide    | Les types qui désactivent un script jusqu'au prochain rechargement quand il échoue ou dure trop longtemps. Vide garde la valeur par défaut : tous les types sauf `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` et `player_login`. `none` ne désactive aucun script. Une liste remplace l'ensemble par défaut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `errorLogLimit`         | entier, `0` pour aucune limite         | `0`     | Combien d'erreurs le journal nomme pour un script. À la limite, une ligne indique que le script en a journalisé autant, et ses erreurs suivantes ne sont plus journalisées jusqu'au prochain rechargement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `timeLimitMs`           | millisecondes, au moins 1              | `50`    | Combien de temps une exécution de script peut durer avant d'être arrêtée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `tickBudgetMs`          | millisecondes, `0` pour aucune limite  | `0`     | Le maximum que tous les scripts réunis peuvent utiliser dans un tick du serveur. Une exécution de script qui devrait démarrer après cela attend le tick suivant, et les fonctions planifiées arrivées à échéance attendent dans la file                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxScheduledPerScript` | entier, `0` pour aucune limite         | `0`     | Combien de fonctions planifiées un script peut avoir en attente à la fois. Les suivantes sont abandonnées                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `respectClaims`         | `true` ou `false`                      | `false` | `true` : `placeStructure`, `summon`, la forme avec position de `capability` et de `scanAt` refusent un emplacement situé dans un claim où le joueur du script ne peut pas construire. Sans joueur, tout claim est refusé. `false` ignore les claims                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `commands.scriptLevel`  | `0` à `4`                              | `2`     | Le niveau de permission avec lequel `rdpl.runCommand` lance sa commande. `2` permet ce qu'un bloc de commande peut lancer, `4` tout                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `commandLevels`         | liste de `name=level`                  | vide    | Se règle dans les `settings` d'un modèle de monde, par exemple `["gate=3", "weight own=0", "talk open=2"]`. Le niveau de permission de chaque partie de `/rdplserver`, une entrée `name=level` par partie, sur l'échelle qu'utilise `goto` : `4` ferme une partie à tout le monde, `3` aux opérateurs, `2` aussi aux blocs de commande, `0` à n'importe qui. Une partie non listée garde son propre niveau : `2` pour `card`, `data`, `portway`, `environment`, `season`, `portal` et `talk open`, `0` pour `intro`, `team`, `round`, `game`, `sneak`, `talk` et `weight own`, soit le simple `/rdplserver weight` qui lit votre propre poids, le réglage `commandLevel` des revendications pour `claim`, `unclaim` et `claims`, et `3` pour toutes les autres. `goto` et `game` conservent `gotoLevel` et `gameLevels`. La complétion par tabulation ne propose que les parties qu'un expéditeur peut lancer |

## La couche de contrôle

*contrôle*

Tout ce qui arrête ou modifie la génération est regroupé, et chaque groupe a une clé dans la catégorie `control` de la configuration, avec trois valeurs :

| Valeur    | Ce qu'elle signifie                                                 |
| --------- | ------------------------------------------------------------------- |
| `default` | Le pack décide. Les valeurs par défaut du mod comblent le reste     |
| `global`  | Les réglages du pack sont ignorés, valeurs par défaut du mod        |
| `off`     | Le groupe est entièrement désactivé et aucun pack ne peut l'activer |

Les groupes sont `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` et `server`.

Les réglages se résolvent **biome → modèle de monde → défaut**. La configuration décide seulement qui l'emporte ; les réglages eux-mêmes vont dans le bloc `settings` d'un modèle de monde. Les versions plus anciennes les lisent aussi dans la configuration : une valeur laissée là est ignorée, alors déplacez-la dans un modèle de monde :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

Quand le contrôle d'un groupe est sur `default`, ceux-ci l'emportent ; sur `global`, ils sont ignorés et les valeurs par défaut du mod s'appliquent ; et sur `off`, le groupe entier ne fait rien, quoi que dise un pack.

[Sommaire](../../HOWTO.md#français) · [← Précédent](08-game-modes.md) · [Suivant →](09-control-2.md)
