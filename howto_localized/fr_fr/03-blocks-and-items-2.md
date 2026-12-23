[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-1.md) · [Suivant →](04-crafting-loot-and-trade.md)

## Objets

*blocs et objets*

`<namespace>/items/*.json`

Le chemin du fichier est le nom de registre de l'objet : `mypack/items/ruby.json` enregistre donc `mypack:ruby`. Les clés à l'intérieur de `variants` nomment les valeurs de métadonnée de cet objet unique, et le modèle de chacune se place dans `models/item/ruby/<key>.json`.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Types d'objets

*objets*

| Type                | Ce que vous obtenez                                                                                                                                                       |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Un objet simple. Utilisé quand `type` est absent                                                                                                                          |
| `food`              | Se mange, avec faim et saturation                                                                                                                                         |
| `drink`             | Se boit au lieu de se manger, et rend un récipient vide                                                                                                                   |
| `tool`              | Pioche, hache, pelle ou épée à partir d'un matériau                                                                                                                       |
| `armor`             | Casque, plastron, jambières ou bottes à partir d'un matériau                                                                                                              |
| `seed`              | Plante l'une de vos cultures                                                                                                                                              |
| `potion`            | Applique vos effets de potion à l'utilisation                                                                                                                             |
| `portway`           | Se rend à un relais : ouvre le menu de toutes les étapes ou va à celui auquel il est lié. Voir [Relais](03-blocks-and-items-1.md#relais)                                  |
| `potion_bottle`     | Contient vos types de potions, et les affiche dans un onglet créatif                                                                                                      |
| `container_upgrade` | Transforme un conteneur posé en un plus grand, en gardant son contenu. Voir [Améliorer un conteneur](03-blocks-and-items-1.md#améliorer-un-conteneur)                     |
| `rocket`            | Place l'une de vos variantes de fusée Galacticraft sur un pas de tir                                                                                                      |
| `record`            | Un disque musical qui se joue dans une jukebox. Ses clés `jukebox` sont décrites plus bas                                                                                 |
| `bow`               | Un arc avec sa propre durabilité, son objet de réparation, ses dégâts de flèche, sa vitesse de flèche, son temps de tir et sa dispersion. Ses clés sont décrites plus bas |

Un `potion_bottle` énumère ce qu'il peut contenir avec `potionTypes`, un tableau de noms de types de potions tel que `["mypack:ruby_tonic"]`. Avec une liste vide, il n'enregistre rien, et le journal le signale.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Clé         | Signification                                                                                                                                                            |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `splash`    | Un nom d'objet, tel qu'un autre `potion_bottle` ou `minecraft:splash_potion`. La poudre à canon dans le support d'alchimie transforme ce flacon en lui. Par défaut aucun |
| `lingering` | Un nom d'objet que le souffle de dragon transforme la forme `splash` en, donc il a besoin de `splash`. Par défaut aucun                                                  |

Un `rocket` nomme avec `rocket` la variante d'entité qu'il place. Il a besoin de Galacticraft ; sans lui, ou sans `rocket`, il n'enregistre rien, et le journal le signale. Voir Fusées de Galacticraft sous Variantes d'entités.

Un `record` est un disque musical. Son objet `jukebox` nomme le morceau et dit comment il se comporte dans une jukebox.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Clé                  | Requis | Valeur             | Défaut                                    | Rôle                                                                                                                                                                                                                          |
| -------------------- | ------ | ------------------ | ----------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | oui    | identifiant de son | aucun                                     | Le morceau que joue la jukebox. Sans lui, une erreur est journalisée et l'objet ne s'enregistre pas                                                                                                                           |
| `jukebox.ticks`      | non    | entier, 1 ou plus  | le morceau ne se termine jamais tout seul | La durée du morceau en ticks. 1.12.2 l'ignore, car une jukebox de 1.12.2 ne termine jamais un morceau                                                                                                                         |
| `jukebox.comparator` | non    | 0 à 15             | voir plus bas                             | Le niveau qu'un comparateur lit sur une jukebox qui contient le disque. Omis, 1.12.2 garde le niveau vanilla, et 1.20.1 et les versions suivantes donnent 1. Une valeur hors de 0 à 15 est journalisée et traitée comme omise |

Un `bow` est un arc qui vous est propre. Toutes les clés sont facultatives, et un arc sans aucune d'elles est l'arc vanilla.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Clé          | Requis | Valeurs                                               | Défaut                  | Rôle                                                                                                                                                                           |
| ------------ | ------ | ----------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `durability` | non    | entier, 0 ou plus                                     | `384`                   | Tirs avant qu'il ne casse. `0` ne s'use jamais                                                                                                                                 |
| `repair`     | non    | identifiant d'objet, ou `#` suivi d'un nom de minerai | aucun                   | Ce qui le répare à l'enclume. Un nom de minerai tel que `#gemRuby` accepte tout objet portant ce nom de dictionnaire de minerai                                                |
| `damage`     | non    | flottant, 0 ou plus                                   | `1.0`                   | Multiplie les dégâts de base de la flèche. La puissance s'ajoute par-dessus, comme en vanilla                                                                                  |
| `velocity`   | non    | flottant, 0 ou plus                                   | `1.0`                   | Multiplie la vitesse de la flèche. Une flèche plus rapide frappe aussi plus fort, comme en vanilla                                                                             |
| `drawTime`   | non    | flottant, 0,05 ou plus                                | `1.0`                   | Met à l'échelle les 20 ticks que prend un tir complet. `0.5` tire en 10 ticks. L'animation de tension la suit, si bien que les valeurs `pull` du modèle vont toujours de 0 à 1 |
| `inaccuracy` | non    | flottant, 0 ou plus                                   | `1.0`                   | À quel point les flèches dévient. `0` vole droit                                                                                                                               |
| `ammo`       | non    | liste d'identifiants d'objets                         | n'importe quelle flèche | Seuls ces objets chargent l'arc. Un objet qui n'est pas un objet flèche tire une flèche simple, et est ramassé comme une flèche simple                                         |

L'arc ne réagit pas aux clés d'un objet d'un autre type : elles sont journalisées et ignorées. Le modèle est le vôtre : donnez-lui les surcharges habituelles `pull` et `pulling`, comme le fait le modèle de l'arc vanilla.

Un objet simple doté de `locates` est une boussole de repérage. Un clic droit cherche le lieu le plus proche portant ce nom et oriente l'objet vers lui, et le porteur est informé de l'endroit où l'aiguille s'est arrêtée. Le nom est une structure vanilla comme `Village`, l'identifiant d'un biome comme `minecraft:river`, ou un nom enregistré avec `locateAs`. L'objet ne se cumule pas, et `cooldown` fixe le temps pendant lequel il refuse une nouvelle recherche.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

La cible est conservée dans la pile : l'objet continue de la montrer jusqu'au prochain clic droit, et tourne sur lui-même dans toute autre dimension. L'aiguille est dessinée par le modèle propre à l'objet, qui reprend la même surcharge `angle` que la boussole vanilla, une entrée par image :

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un objet simple avec `sleepingBag` est un sac de couchage. Un clic droit sur le dessus d'un bloc solide, la nuit, allonge celui qui le tient sur le bloc au-dessus. Les conditions sont celles d'un lit : la nuit, une dimension où l'on peut dormir et aucune créature hostile à moins de huit blocs. La nuit est passée quand tous les joueurs dorment, comme avec les lits. Se réveiller ne change pas le point d'apparition, et le sac reste dans l'inventaire. `cooldown` l'empêche d'être réutilisé aussitôt.

### Clés de fichier d'objet

*objets*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nom de `locates` qui commence par `#` est un tag, et cette version n'a pas de tags de structure : l'objet est enregistré sans `locates`, et le journal le signale.

| Clé                   | Requis              | Valeur                                                       | Défaut                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------- | ------------------- | ------------------------------------------------------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`            | oui                 | objet de nom de variante vers variante                       |                            | Une entrée par valeur de métadonnée. La clé nomme cette valeur dans l'état de bloc, le chemin du modèle et la clé de langue. Le nom de registre vient du chemin du fichier lui-même                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `type`                | non                 | l'un des types ci-dessus                                     | `basic`                    | Le type que prend l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `creativeTab`         | non                 | nom d'onglet                                                 | aucun                      | L'onglet où il apparaît                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `material`            | tool, armor         | nom de matériau                                              | aucun                      | Celui de vos matériaux dont il est fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `toolClass`           | outil               | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | aucun                      | De quel outil il s'agit. Le `hoe` est une houe vanilla faite du matériau : elle laboure comme la houe du jeu, et `attackSpeed` ne s'y applique pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `durability`          | arc                 | entier, 0 ou plus                                            | `384`                      | Tirs avant qu'un arc ne casse. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `repair`              | arc                 | identifiant d'objet ou nom de minerai `#`                    | aucun                      | Ce qui répare un arc. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `damage`              | arc                 | flottant                                                     | `1.0`                      | Multiplie les dégâts d'une flèche. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `velocity`            | arc                 | flottant                                                     | `1.0`                      | Multiplie la vitesse d'une flèche. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `drawTime`            | arc                 | flottant                                                     | `1.0`                      | Met à l'échelle le temps de tension complet. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `inaccuracy`          | arc                 | flottant                                                     | `1.0`                      | Écart maximal des flèches. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ammo`                | arc                 | liste d'identifiants d'objets                                | n'importe quelle flèche    | Ce qui charge l'arc. Voir [Types d'objets](#types-dobjets)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `slot`                | armor               | `head`, `chest`, `legs`, `feet`                              | aucun                      | Où il se porte. `helmet`, `chestplate`, `leggings` et `boots` fonctionnent aussi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `eat`                 | food                | booléen                                                      | `false`                    | `true` : utilise l'animation de repas. `false` : pas d'animation de repas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `alwaysEdible`        | food                | booléen                                                      | `false`                    | `true` : peut se manger avec une barre de faim pleine. `false` : seulement quand on a faim, comme en vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `useDuration`         | drink, potion       | entier, ticks                                                | `32`                       | Pour `drink` et `potion` : combien de temps il faut pour le boire, en ticks (20 ticks = 1 seconde). Les autres types l'ignorent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `attackReach`         | non                 | flottant, blocs                                              | `3.0`                      | Jusqu'où porte un coup avec l'objet dans la main principale. Vaut aussi pour le clic droit sur des créatures. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sweep`               | non                 | objet                                                        | aucun                      | Blesse aussi d'autres créatures autour d'un coup à pleine force. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `combo`               | non                 | objet                                                        | aucun                      | Les coups portés à au plus `window` ticks d'écart parcourent `steps`. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `fireSeconds`         | non                 | entier, 0 ou plus                                            | `0`                        | Un coup qui touche met la cible en feu pendant ce nombre de secondes. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `fireSkips`           | non                 | liste d'identifiants d'entités ou de types                   | aucun                      | Mobs qu'un coup réussi ne met jamais en feu, comme ceux que `finisher` gère déjà. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `finisher`            | non                 | objet                                                        | aucun                      | Un coup de finition contre les mobs listés, porté après le coup, à la fin du tick. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `chargeLeap`          | non                 | objet                                                        | aucun                      | Maintenir l'utilisation puis la relâcher pour lancer le joueur. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `landingSlam`         | non                 | objet                                                        | aucun                      | Un atterrissage après assez de temps en l'air blesse et touche tout ce qui est proche. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fallImmune`          | non                 | booléen                                                      | `false`                    | Armure uniquement. `true` sur une pièce `feet` : celui qui la porte ne subit aucun dégât de chute. Un autre emplacement ou un autre type journalise une erreur, et la clé est ignorée                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `explosionResistance` | non                 | flottant, 0 à 1                                              | `0`                        | Armure uniquement. La part des dégâts d'explosion retirée, `0.1` vaut dix pour cent. Additionnée sur les pièces portées et plafonnée à `1`. Elle est retirée avant que les points d'armure ne comptent                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `knockbackResistance` | non                 | flottant, 0 à 1                                              | `0`                        | Armure uniquement. Résistance au recul ajoutée tant que la pièce est portée dans son propre emplacement, `0.6` vaut soixante pour cent et `1` signifie aucun recul. Elle s'ajoute à la résistance générique au recul de celui qui la porte et disparaît quand la pièce est retirée                                                                                                                                                                                                                                                                                                                                             |
| `attractItems`        | non                 | objet                                                        | aucun                      | Attire les objets lâchés vers le porteur à chaque tick : sur une armure tant qu'elle est portée, sur tout autre objet tant qu'il est dans la main principale. Voir plus bas                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `heldSound`           | non                 | nom de son                                                   | aucun                      | Un son qui tourne en boucle pour le joueur qui tient l'objet dans l'une des mains, comme le bourdonnement d'un sabre laser, et qui s'arrête dès que l'objet est changé ou rangé. Seul le porteur l'entend, à plein volume et sans direction. Le son n'a besoin d'aucune entrée `sounds.json` autre que celle qui nomme le fichier                                                                                                                                                                                                                                                                                              |
| `onHit`               | non                 | tableau d'objets                                             | aucun                      | Chaque entrée applique un effet de potion et/ou des dégâts de zone quand un coup touche. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `unbreakable`         | non                 | `true` ou `false`                                            | `false`                    | L'objet ne s'use pas et n'affiche aucune barre de durabilité                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `noBlockBreak`        | non                 | `true` ou `false`                                            | `false`                    | Un coup avec l'objet dans la main principale ne casse aucun bloc, comme le fait une épée créative                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `attackSpeed`         | non                 | flottant                                                     | adapté à la classe d'outil | Pour `tool`, l'attribut de vitesse d'attaque, comme `-2.4` pour une épée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `cooldown`            | non                 | entier, ticks                                                | `0`                        | Pour `food`, `drink` et `potion`, durée pendant laquelle l'objet refuse d'être réutilisé après avoir été consommé, `runs` et `script` s'exécutant une fois qu'il l'est ; pour un objet qui `rolls`, délai entre deux lancers ; pour un objet qui `runs`, délai avant le clic droit suivant, affiché par le balayage de recharge vanilla de l'objet                                                                                                                                                                                                                                                                             |
| `container`           | nourriture, boisson | nom d'objet                                                  | aucun                      | Ce qui reste, comme une bouteille ou un bol, rendu lorsque le dernier objet d'une pile est consommé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `crop`                | seed                | nom de bloc                                                  | aucun                      | La culture qu'il plante                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `soil`                | seed                | nom de bloc                                                  | `minecraft:farmland`       | Sur quoi il peut être planté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway`             | portway             | objet                                                        | aucun                      | Les réglages d'un objet de voyage : les [clés de relais](03-blocks-and-items-1.md#relais) qui valent pour un voyage, plus `consume` et `bind`. Voir [Objets de voyage](03-blocks-and-items-1.md#objets-de-voyage)                                                                                                                                                                                                                                                                                                                                                                                                              |
| `upgrade`             | container_upgrade   | objet                                                        | aucun                      | Les réglages d'un objet d'amélioration de conteneur : `paths`, `consume` et `unopenedLoot`. Voir [Améliorer un conteneur](03-blocks-and-items-1.md#améliorer-un-conteneur)                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rocket`              | rocket              | `namespace:name`                                             | aucun                      | La variante d'entité qu'il place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rolls`               | non                 | `coin`, `d6`, `2d6+1`, un dé ou un paquet                    | aucun                      | Pour un objet simple, un clic droit lance comme le ferait `/rdplserver game` et l'annonce au public par défaut du pack. Voir [Dés et paquets](08-game-modes.md#dés-et-paquets)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `rollStore`           | non                 | nom d'un objectif                                            | aucun                      | Pour un objet avec `rolls`, l'objectif du tableau des scores qui reçoit le total du lancer comme score de son porteur à chaque utilisation. Un objectif qui n'existe pas fait refuser le lancer par une ligne de chat                                                                                                                                                                                                                                                                                                                                                                                                          |
| `bauble`              | non                 | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | aucun                      | L'emplacement Baubles dans lequel l'objet peut être porté, pour tout type d'objet. Ignoré si Baubles n'est pas installé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locates`             | non                 | `Village`, `minecraft:river`                                 | aucun                      | Sur un objet simple, un clic droit cherche le lieu le plus proche de ce nom et oriente l'objet vers lui, comme une boussole. Le nom est une structure ou un biome vanilla, ou un nom enregistré avec `locateAs`. L'objet ne se cumule pas (pile de 1). Voir le paragraphe sur la boussole de repérage, plus haut                                                                                                                                                                                                                                                                                                               |
| `locatesEye`          | non                 | booléen                                                      | `false`                    | `true` : pour un objet qui `locates`, un clic droit qui trouve le lieu lance aussi un œil de l'Ender depuis le porteur vers lui, en volant comme un œil de l'Ender normal                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locatesSound`        | non                 | nom de son                                                   | aucun                      | Pour un objet qui `locates`, un son joué au porteur à chaque clic droit, comme `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `locatesRange`        | non                 | entier, blocs                                                | `0`                        | Pour un objet qui `locates`, à quelle distance peut se trouver le lieu, mesurée à plat depuis le porteur. Un lieu plus éloigné compte comme non trouvé. `0` ne fixe aucune limite                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `passesTurn`          | non                 | booléen                                                      | `false`                    | `true` : pour un objet simple, un clic droit passe le tour de celui qui le tient, comme le fait `/rdplserver game pass`. `false` : un clic droit ne passe pas le tour. Voir [Tours](08-game-modes.md#tours)                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `wornEffects`         | non                 | liste d'effets                                               | aucun                      | Effets de potion maintenus sur le porteur tant que l'objet est dans son emplacement Baubles ou, pour un objet d'armure, porté dans son emplacement d'armure, sous forme de `potion`, `amplifier`, `ambient` et `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornAttributes`      | non                 | liste de modifications d'attributs                           | aucun                      | Modifications d'attributs maintenues sur le porteur tant que l'objet est dans son emplacement Baubles ou, pour un objet d'armure, porté dans son emplacement d'armure, sous forme de `attribute`, `amount` et `operation`                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sleepingBag`         | non                 | booléen                                                      | `false`                    | `true` : pour un objet simple, un clic droit sur le dessus d'un bloc couche celui qui le tient pour dormir, en sautant la nuit comme le fait un lit. Il ne fixe jamais le point d'apparition et n'est pas consommé. Ne marche qu'où dormir est permis. Ignoré avec `locates`, `rolls` ou `passesTurn`. `false` : un clic droit ne couche pas celui qui le tient                                                                                                                                                                                                                                                                |
| `firework`            | non                 | objet                                                        | aucun                      | Un clic droit lance ou fait éclater un feu d'artifice, pour tout type d'objet. Voir [Feux d'artifice](#feux-dartifice)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `runs`                | non                 | id de fonction                                               | aucun                      | Un clic droit, dans les airs ou sur un bloc, exécute la fonction en tant que le porteur et à sa position, côté serveur. Il fonctionne sur les objets simples et s'exécute après l'usage fixe de `rolls`, `locates`, `passesTurn` ou `sleepingBag` lorsque l'objet en a un ; les objets outil, armure et conteneur gardent leur propre clic droit. Un objet de nourriture, de boisson ou de potion l'exécute une fois consommé, et un script qui renvoie `"cancel"` annule le délai de recharge. Une fonction qu'aucun pack ne fournit est consignée et rien ne s'exécute. Sans elle, le clic droit fait ce qu'il faisait avant |
| `script`              | non                 | texte                                                        | aucun                      | Un script à exécuter au clic droit, voir [Scripts](09-control-1.md#scripts). Il peut être défini en même temps que `runs`. Un script dont le résultat est `"cancel"` ignore le délai de l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `needs`               | non                 | objet                                                        | aucun                      | Ce qu'un joueur doit remplir pour utiliser l'objet du tout. Un joueur qui ne le remplit pas ne peut ni faire un clic droit ni frapper avec l'objet, et on lui indique qu'il ne peut pas encore l'utiliser. Les clés sont `advancement` et les clés de position d'un `unlock` de gate : `team`, `notTeam`, `anyTeam`, `tag`, `objective` avec `scoreAtLeast`, et `scoreOf`. Voir l'exemple ci-dessus                                                                                                                                                                                                                            |
| `scriptFile`          | non                 | chemin                                                       | aucun                      | Idem, sous forme de chemin sous `scripts/` se terminant par `.js`, voir [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`            | non                 | liste d'ids de mods ou de namespaces de packs                | aucun                      | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `weight`              | non                 | nombre à partir de 0                                         | aucun                      | Poids porté d'un de ces objets (pour un bloc, celui de son objet), dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireResistant`       | non                 | booléen                                                      | `false`                    | `true` : l'objet lâché ne brûle pas dans le feu ni dans la lave                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rarity`              | non                 | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat  | `common`                   | Fixe la rareté de l'objet, qui colore son nom. Une couleur telle que `gold` ou `dark_purple` fonctionne aussi. Elle l'emporte sur la `rarity` propre à chaque variante. Un nom inconnu est signalé dans le journal et l'objet devient `common`                                                                                                                                                                                                                                                                                                                                                                                 |
| `rarityWhen`          | non                 | liste d'objets                                               | aucune                     | Une rareté qui dépend de la pile. Chaque entrée a un `rarity`, écrit comme ci-dessus, et `nbt` (SNBT que les données de la pile doivent contenir), `damage` (les métadonnées de la pile), ou les deux. La première entrée qui correspond l'emporte sur `rarity`                                                                                                                                                                                                                                                                                                                                                                |
| `glint`               | non                 | booléen                                                      | inchangé                   | `true` : l'objet affiche toujours le reflet d'enchantement. `false` : il ne l'affiche jamais, même enchanté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `enchantability`      | non                 | entier, 0 ou plus                                            | inchangé                   | Qualité des enchantements qu'une table donne à l'objet, sur tout type d'objet. L'or vaut 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `full3d`              | non                 | booléen                                                      | inchangé                   | `true` : tenu comme un outil ou une épée. `false` : tenu comme un objet simple                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `attributes`          | non                 | objet                                                        | aucun                      | Modificateurs d'attributs ajoutés à ceux de l'objet, comme `{"generic.attackDamage": 4}`. La forme longue, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, fixe aussi `operation` (`0` à `2`) et `slot` : `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sans `slot`, l'emplacement naturel de l'objet sert : son emplacement d'armure pour une armure, la main secondaire pour un bouclier, la main principale sinon. Les modificateurs s'ajoutent à ceux de l'objet, donc une épée de fer avec `+4` de dégâts d'attaque affiche `1 + 5 + 4 = 10`                                           |
| `repair`              | non                 | `false`, ou un id d'objet, `ns:id:meta`, `#ore` ou `*`       | aucun                      | `false` refuse la réparation à l'enclume, même si deux objets identiques se combinent encore. Une chaîne désigne ce qui répare l'objet, au coût vanilla. `true` ou une chaîne vide est signalé dans le journal et laisse la réparation intacte. La `repair` de l'objet l'emporte sur tout fichier de règles d'enclume et fonctionne même enclumes désactivées. Sur un `bow`, une chaîne reste le matériau de réparation propre à l'arc, comme avant                                                                                                                                                                            |

`attractItems` accepte `radius`, en blocs (`4.0`, de 0.5 à 32), et `strength`, la force avec laquelle chaque tick pousse un objet vers vous, en blocs par tick au carré (`0.004`, de 0.0001 à 0.2 ; la gravité vaut 0.04). Les objets qu'on ne peut pas encore ramasser sont laissés en place. Deux pièces avec `attractItems` attirent chacune, donc leurs effets s'additionnent. Une clé réglée sur une valeur hors de sa plage consigne une erreur et prend la valeur par défaut.

### Feux d'artifice

*objets*

Un objet `firework` sur n'importe quel objet, quel que soit son `type`, fait lancer une fusée au clic droit. La fusée est une fusée vanilla : son vol, son éclatement vanilla et ses dégâts fonctionnent comme d'habitude, et les éclatements de particules propres à l'objet viennent s'y ajouter.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Clé          | Requis | Valeur                           | Défaut   | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------ | -------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | non    | objet                            | aucun    | Un clic droit avec l'objet lance ou fait éclater un feu d'artifice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `replaceUse` | non    | booléen                          | `false`  | `false` : un objet qui a déjà un clic droit (nourriture, boisson, outil, `rolls`, `locates`, etc.) le garde, et le feu d'artifice ne part qu'en étant accroupi. Un objet sans usage propre tire sur un simple clic. `true` : un simple clic tire toujours et l'usage propre de l'objet est perdu                                                                                                                                                                                                                                                        |
| `mode`       | non    | `launch` ou `burst`              | `launch` | `launch` : une fusée monte pendant `flight` puis éclate. `burst` : la fusée éclate aussitôt sur la cible                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `on`         | non    | `block`, `air` ou `both`         | `block`  | `block` : clic droit sur un bloc, et la fusée se dresse sur la face visée comme une fusée vanilla. `air` : clic droit en l'air, et elle part à 2 blocs dans la direction du regard. `both` : l'un ou l'autre                                                                                                                                                                                                                                                                                                                                            |
| `flight`     | non    | entier de `0` à `3`              | `1`      | Durée du vol comme dans vanilla, où `1` vaut environ une seconde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `consume`    | non    | booléen                          | `true`   | `true` : un objet est consommé par lancer. Le mode Créatif n'en consomme jamais. `false` : aucun objet n'est consommé                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `dispense`   | non    | booléen                          | `true`   | `true` : un distributeur tire l'objet comme une fusée : `launch` du côté vers lequel il est tourné, `burst` sur le bloc devant lui. `false` : le distributeur lâche l'objet comme il le fait sans `firework`                                                                                                                                                                                                                                                                                                                                            |
| `explosions` | non    | liste                            | aucun    | Les éclatements vanilla, chacun avec les clés ci-dessous. Une liste vide signifie ni éclatement vanilla ni dégâts vanilla                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | non    | identifiant de fonction ou objet | aucun    | Une fonction exécutée à la position de la fusée à chaque détonation, côté serveur. L'événement de script `firework_burst` se déclenche au même moment. Une fonction qu'aucun pack ne fournit est journalisée et rien ne s'exécute. La forme objet accepte `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). La fonction s'exécute d'abord, puis le script, avec `pos` disponible. Un script en échec est journalisé et ne change rien |
| `burst`      | non    | objet ou liste d'objets          | aucun    | Les éclatements propres à l'objet : des particules d'objet projetées depuis la position de la fusée à sa détonation. Un objet seul compte comme une liste d'un élément                                                                                                                                                                                                                                                                                                                                                                                  |

**Clés d'une entrée `explosions`**

| Clé                | Requis | Valeur                                                   | Défaut                       | Ce qu'elle fait                                                                           |
| ------------------ | ------ | -------------------------------------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------- |
| `shape`            | non    | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                 | La forme vanilla de cet éclatement                                                        |
| `colors`, `fade`   | non    | liste de couleurs hexadécimales                          | `colors` blanc, `fade` aucun | Les couleurs et les couleurs vers lesquelles il s'estompe, comme les teintures vanilla    |
| `trail`, `twinkle` | non    | booléen                                                  | `false`                      | `true` : la traînée et le scintillement de vanilla. `false` : aucun des deux n'est ajouté |

**Clés d'une entrée `burst`**

| Clé        | Requis                 | Valeur                                   | Défaut                                               | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                      |
| ---------- | ---------------------- | ---------------------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `particle` | sans `texture`         | nom d'objet                              | aucun                                                | L'objet dont l'icône apparaît dans les particules. Obligatoire sauf si `texture` est renseigné, sinon l'entrée est ignorée avec une erreur dans le journal                                                                                                                                                                           |
| `texture`  | non                    | chemin de texture                        | aucun                                                | Une particule dessinée à partir d'une texture au lieu d'un objet : `mypack:particle/popcorn` correspond à `assets/mypack/textures/particle/popcorn.png`. Nécessite RDPL côté client ; un client sans lui ne voit aucune particule issue de cette entrée. Si `particle` et `texture` sont tous deux renseignés, `texture` est utilisé |
| `count`    | non                    | entier de `1` à `200`                    | `40`                                                 | Nombre de particules                                                                                                                                                                                                                                                                                                                 |
| `speed`    | non                    | décimal                                  | `0.3`                                                | Vitesse des particules, en blocs par tick                                                                                                                                                                                                                                                                                            |
| `pattern`  | non                    | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                             | `sphere` : dans toutes les directions. `ring` : un cercle horizontal à plat. `fountain` : un cône vers le haut. `points` : la liste `points`                                                                                                                                                                                         |
| `points`   | avec `pattern: points` | liste de `[x, y, z]`                     | aucun                                                | Une particule par point, projetée dans cette direction mise à l'échelle de `speed`. `count` est ignoré. Sans point utilisable, l'entrée est ignorée                                                                                                                                                                                  |
| `spread`   | non                    | décimal de `0` à `1`                     | `0`                                                  | Variation aléatoire ajoutée à chaque direction                                                                                                                                                                                                                                                                                       |
| `delay`    | non                    | entier de `0` à `40`                     | `0`                                                  | Ticks après la détonation auxquels cette entrée part, depuis l'endroit où la fusée a éclaté                                                                                                                                                                                                                                          |
| `sound`    | non                    | nom de son                               | l'explosion quand `explosions` est vide, sinon aucun | Un son que le serveur joue à la détonation. L'éclatement vanilla joue le sien                                                                                                                                                                                                                                                        |

**N'importe quelle forme est une donnée.** Un motif `points` prend les directions que vous écrivez, donc un cœur, une lettre ou un anneau de grains n'a besoin d'aucun code. Donnez-lui autant d'entrées que la forme en demande, et servez-vous de `delay` pour en dessiner une après l'autre.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Fabriquer un feu d'artifice**

Un pack peut fabriquer une fusée et une étoile comme recettes qui lui sont propres. Les recettes sont dynamiques : aucune des deux ne figure dans le livre de recettes ni dans JEI. Une fusée fabriquée décolle avec le vol et les éclats vanilla issus de sa grille, et non avec `flight` et `explosions` de l'objet `firework` de l'objet ; ses propres entrées `burst` proviennent toujours de cet objet. Une fusée fabriquée sans étoile n'a aucun éclat vanilla, et `explosions` n'est pas ajouté, comme dans vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Clés d'une recette de fusée**

| Clé         | Obligatoire | Valeur                                   | Défaut                              | Effet                                                                                                                                             |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | oui         | `resourcedatapackloader:firework_rocket` | aucun                               | Le type de recette                                                                                                                                |
| `result`    | non         | objet avec `item` et `count`             | `minecraft:fireworks`, quantité `3` | La fusée fabriquée                                                                                                                                |
| `paper`     | non         | objet                                    | `minecraft:paper`                   | Le seul papier que la grille prend                                                                                                                |
| `powder`    | non         | objet                                    | `minecraft:gunpowder`               | Le vol : le nombre de poudre dans la grille, de `1` à `maxPowder`                                                                                 |
| `star`      | non         | objet                                    | `minecraft:firework_charge`         | Chaque étoile de la grille ajoute son éclat vanilla, issu de son `Explosion`. Une étoile sans éclat n'ajoute rien. Un nombre quelconque d'étoiles |
| `maxPowder` | non         | entier `1` à `3`                         | `3`                                 | La plus grande quantité de poudre que la grille prend                                                                                             |

**Clés d'une recette d'étoile de feu d'artifice**

| Clé                   | Obligatoire | Valeur                                                   | Défaut                                                                       | Effet                                                                                                                                                                  |
| --------------------- | ----------- | -------------------------------------------------------- | ---------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | oui         | `resourcedatapackloader:firework_star`                   | aucun                                                                        | Le type de recette                                                                                                                                                     |
| `result`              | non         | objet avec `item` et `count`                             | `minecraft:firework_charge`, quantité `1`                                    | L'étoile fabriquée                                                                                                                                                     |
| `powder`              | non         | objet                                                    | `minecraft:gunpowder`                                                        | Exactement une dans la grille crée une nouvelle étoile. Sans poudre, la grille estompe une étoile de l'objet résultat : ses colorants deviennent les couleurs du fondu |
| `shapes`              | non         | liste d'objets avec `ingredient` et `shape`              | boule de feu `large_ball`, pépite d'or `star`, tête `creeper`, plume `burst` | Les formes. Une liste `shapes` renseignée remplace la liste vanilla. Au plus un objet de forme dans la grille                                                          |
| `shapes[].ingredient` | oui         | objet                                                    | aucun                                                                        | L'objet qui donne la forme                                                                                                                                             |
| `shapes[].shape`      | oui         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | aucun                                                                        | La forme vanilla qu'il donne                                                                                                                                           |
| `flicker`             | non         | objet                                                    | `minecraft:glowstone_dust`                                                   | Ajoute le scintillement vanilla. Au plus un dans la grille                                                                                                             |
| `trail`               | non         | objet                                                    | `minecraft:diamond`                                                          | Ajoute la traînée vanilla. Au plus une dans la grille                                                                                                                  |

Les colorants de la grille donnent les couleurs, comme dans vanilla. Un objet étoile de pack affiche les mêmes couleurs et la même infobulle de forme qu'une étoile vanilla. Un ingrédient qui correspond à deux clés, comme une poudre qui est aussi une étoile, prend la première clé vérifiée ; les ingrédients de poudre et d'étoile qui se chevauchent ne sont donc pas pris en charge.

**Le déclencheur est un clic droit.** Lancer et frapper ne sont pas des déclencheurs, puisqu'aucune clé d'objet ne les décrit. `cooldown` est la clé d'objet ordinaire et s'applique après un lancer. Une fusée avec `explosions` blesse les créatures proches exactement comme une fusée vanilla, et avec une liste vide elle ne fait aucun dégât. L'élan de l'élytre n'est pas couvert.

### Objets dérivés

*objets*

`<namespace>/items/*.json`

Un objet dérivé est un objet à part entière qui repose sur le comportement d'un autre objet. Nommez la base avec `item`, comme une variante d'entité nomme son `entity`, et le fichier reçoit une copie de la classe et des champs de cet objet sous son propre nom de registre. L'objet de base reste inchangé. Vous modifiez ensuite les champs avec `set`, faites renvoyer des valeurs fixes aux méthodes avec `returns`, et ajoutez l'objet à une collection du mod avec `addTo`. Un objet-bloc utilisé comme base est consigné et laissé de côté : copiez son bloc avec un bloc dérivé, voir plus bas. L'objet prend son modèle dans `assets/<ns>/models/item/<name>.json`, comme n'importe quel autre objet.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Clé           | Requis | Valeur                                      | Défaut | Rôle                                                                                                                                            |
| ------------- | ------ | ------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | oui    | `<mod>:<item>`                              |        | L'objet à copier. Il doit être enregistré au chargement de l'objet dérivé, donc utilisez `requires` pour un mod qui le fournit                  |
| `set`         | non    | objet liant chemin de champ pointé à valeur | aucun  | Écrit des champs de la copie. Voir `set` plus bas                                                                                               |
| `returns`     | non    | objet liant nom de méthode à constante      | aucun  | Fait renvoyer une constante aux méthodes de la copie. Voir `returns` plus bas                                                                   |
| `calls`       | non    | objet liant nom de méthode à script         | aucun  | Exécute un script quand une méthode de la copie est appelée. Voir `calls` plus bas                                                              |
| `addTo`       | non    | `<fully.qualified.Class>.<member>`          | aucun  | Ajoute le nouvel objet à une collection statique d'une autre classe. Voir `addTo` plus bas                                                      |
| `name`        | non    | texte                                       | aucun  | Le nom affiché, comme pour les variantes d'entité. Une entrée `returns` pour `getItemStackDisplayName` l'emporte sur lui, et le journal avertit |
| `creativeTab` | non    | nom d'onglet                                | aucun  | L'onglet dans lequel il apparaît                                                                                                                |
| `requires`    | non    | tableau d'identifiants de mods              | aucun  | Laisse l'objet de côté lorsqu'un mod listé n'est pas chargé                                                                                     |
| `inherits`    | non    | le fichier de l'objet parent                | aucun  | Reprend les clés du parent. Le `set` d'un enfant remplace entièrement celui du parent, il n'est pas fusionné                                    |

Ces clés gardent leur sens habituel sur un objet dérivé : `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` et `needs`. Un objet dérivé qui a `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` les exécute sur un clic droit, dans les airs ou sur un bloc, après l'usage propre de l'objet de base, et un script qui renvoie `"cancel"` annule le délai de recharge.

Ces clés n'ont aucun effet sur un objet dérivé, puisqu'elles appartiennent à une classe d'objet RDPL que la copie n'a pas. Chacune qui est présente est consignée une fois puis ignorée : `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` et `passesTurn`. Leur effet, lorsqu'il existe, est déjà dans l'objet de base, ou vous l'écrivez avec `set` et `returns`.

#### Nommer les champs et les méthodes

Les champs et les méthodes s'écrivent avec les noms vanilla lisibles, et non avec les noms obfusqués : `maxDamage`, `efficiency`, `getRarity`. Le nom est cherché d'abord dans la classe de l'objet de base, puis dans chaque superclasse au-dessus, et la première correspondance est utilisée.

Une méthode qui existe avec plusieurs listes de paramètres doit être nommée avec ses types de paramètres entre parenthèses, avec les noms simples des classes et sans espaces : `getItemStackDisplayName(ItemStack)`, ou `name(type,type)` pour deux paramètres. Un nom simple suffit lorsqu'une seule méthode le porte. Si le nom est ambigu, le journal liste les choix. Un nom qui ne correspond à rien est consigné et cette entrée est ignorée.

#### `set`

`set` est un objet liant des chemins de champs pointés à des valeurs. `"maxDamage": 2000` écrit le champ `maxDamage` de la copie. `"toolMaterial.enchantability": 30` traverse l'objet détenu par `toolMaterial` et écrit à cet endroit. Les champs statiques ne sont jamais écrits, car tous les objets partageraient la modification.

| Valeur JSON          | Type du champ                                          | Remarques                                                                                        |
| -------------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------ |
| nombre               | `int`, `long`, `short`, `byte`, `float`, `double`      | Nombres entiers uniquement pour les types entiers, et la valeur doit tenir dans le type          |
| `true`, `false`      | `boolean`                                              |                                                                                                  |
| chaîne               | `String`, `char`                                       | Un `char` prend une chaîne d'un seul caractère                                                   |
| chaîne               | un enum                                                | Un nom de constante, en majuscules ou en minuscules                                              |
| chaîne               | `ResourceLocation`                                     | `mod:name`                                                                                       |
| chaîne               | `ItemStack`                                            | Une pile écrite comme les fichiers de pack l'écrivent ailleurs. Elle ne doit pas être vide       |
| chaîne               | une entrée de registre comme `Item`, `Block`, `Potion` | Le nom de registre. Il doit être enregistré                                                      |
| tableau              | un tableau, ou une `List`, `Set` ou `Collection`       | Chaque élément suit ce tableau. Un champ de collection est remplacé entièrement, jamais complété |
| objet                | tout autre objet                                       | Un objet imbriqué, voir plus bas                                                                 |
| chaîne `<ns>:<item>` | tout autre objet                                       | Réutilise l'objet que cet objet dérivé a construit au même chemin, voir plus bas                 |

**Objets imbriqués.** Un objet JSON sous `set` a les trois mêmes clés que le fichier : `set`, `returns` et `addTo`. Il modifie une copie de l'objet que détient le champ, si bien que l'objet de base et tout ce qui partage cet objet conservent l'original. C'est une copie à l'écriture : seuls les objets le long d'un chemin que vous écrivez sont copiés, et chaque autre champ continue de pointer vers le même objet que la base.

Un matériau d'outil ou d'armure est copié comme une nouvelle constante d'enum, avec son objet de réparation conservé. Tout autre enum en objet imbriqué est refusé, de même qu'un objet d'un paquet `java.`. Les tableaux et collections ne sont pas parcourus : un chemin ne peut pas passer par eux, et un champ de collection est remplacé entièrement à partir d'un tableau JSON.

Une chaîne `"<ns>:<item>"` à la place d'un objet réutilise l'objet de cet objet dérivé au même chemin. Deux objets dérivés peuvent ainsi partager un même matériau, et celui qui est nommé est construit en premier.

**Ce que les constructeurs ont déjà copié.** `ItemTool`, `ItemSword` et `ItemArmor` lisent leur matériau une fois dans le constructeur et gardent les valeurs dans leurs propres champs. Modifier le matériau imbriqué ne change pas celles-ci. Définissez-les sur l'objet : `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, et le niveau de récolte dans `toolClasses`. Un matériau imbriqué ne modifie que ce qui en est lu plus tard : l'aptitude à l'enchantement, l'objet de réparation et le nom du matériau d'outil.

#### `returns`

`returns` est un objet liant un nom de méthode à la constante que la méthode renvoie désormais. La copie remplace la méthode et renvoie cette valeur. Les nombres, booléens et chaînes s'écrivent directement. Un enum prend le nom de sa constante, une pile d'objets ou une entrée de registre prend son nom sous forme de chaîne, et ils sont recherchés une fois que tous les objets sont enregistrés, de sorte qu'ils peuvent nommer un objet chargé plus tard. Un nom toujours non enregistré à la fin est consigné et le comportement de base reste.

Une méthode est refusée, et l'entrée omise, lorsqu'elle est statique, finale, privée, de visibilité paquet hors du paquet de la base, ou ne renvoie aucune valeur. Une constante du mauvais type est refusée également. Un objet imbriqué sous `returns` ne fonctionne que pour les méthodes sans argument : c'est une copie de ce que la méthode renvoie, corrigée comme un objet `set` imbriqué, et c'est cette copie que la méthode renvoie.

#### `calls`

`calls` exécute un script quand le jeu appelle une méthode, au lieu de renvoyer une constante. Les clés nomment les méthodes comme pour `returns`, avec les types de paramètres quand le nom est surchargé. Chaque valeur est un script écrit comme tout autre script RDPL : `script` pour du code en ligne, ou `scriptFile` pour un fichier sous `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nom    | Ce que le script reçoit                                                                                                                                 |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | L'objet lui-même                                                                                                                                        |
| `args` | Un tableau JavaScript des arguments de la méthode, dans l'ordre                                                                                         |
| `rdpl` | L'API de script. Son monde est le monde passé en argument s'il y en a un, sinon la Surface ; son joueur est le joueur passé en argument, le cas échéant |

La valeur avec laquelle le script se termine devient le résultat de la méthode, convertie au type de retour : un nombre pour un type numérique, `true` ou `false` pour un booléen, un objet de la bonne classe, ou une chaîne pour une pile d'objets, un enum ou une entrée de registre, de la même façon que `returns` les lit. Un script qui se termine sans valeur (`undefined`), qui échoue ou qui renvoie une valeur du mauvais type laisse la méthode de base s'exécuter, et le journal le dit une fois par méthode. Une méthode sans valeur de retour est admise ici : le script tourne à sa place, et la méthode de base ne tourne que si le script échoue.

Le script ne tourne que sur le serveur logique. Quand une méthode est appelée côté client, la méthode de base tourne. Une méthode est refusée, et l'entrée omise, lorsqu'elle est statique, finale, privée, ou de visibilité paquet hors du paquet de la base. Quand une méthode est nommée à la fois dans `returns` et dans `calls`, `calls` l'emporte et le journal le dit.

#### `addTo`

`addTo` est `<fully.qualified.Class>.<member>`. Le membre est un champ statique `Collection`, ou un getter statique sans argument écrit avec les parenthèses vides, comme `com.example.Registry.items()`. Une fois tout enregistré, le nouvel objet est ajouté à cette collection s'il n'y figure pas déjà, et seulement si le type d'élément de la collection accepte l'objet. Utilisez-le pour un mod qui tient sa propre liste d'objets, afin que la copie soit traitée comme l'original.

#### Ce que la copie n'obtient pas

Une copie est un objet distinct dont les champs de la base ont été copiés, donc les points suivants ne sont pas repris :

- Les tests d'identité comme `== ModItems.X`, et les comparaisons `getClass`. Le code qui teste l'objet de base ne reconnaît pas la copie.
- Les enregistrements liés à l'objet de base : son modèle, son gestionnaire de couleur, ses entrées de dictionnaire de minerais, ses sous-types JEI et ses recettes. Donnez-en à la copie.
- Les effets de bord du constructeur, comme un enregistrement fait par le constructeur de la base.
- Les champs non nommés dans `set`. Les champs mutables restent partagés avec la base : une liste ou une map de l'un est la même liste ou map de l'autre.

Une base à sous-types les conserve, avec un modèle à la métadonnée 0. Mettez `"hasSubtypes": false` dans `set` si la copie est un objet unique.

#### Ordre et requires

Un objet dérivé dont la base est un autre objet dérivé, ou qui réutilise l'objet d'un autre, est construit après lui. Si des objets dérivés dépendent les uns des autres en boucle, tous sont consignés et laissés de côté. Un objet dérivé dont `requires` n'est pas satisfait est ignoré, si bien qu'une base venant d'un autre mod a besoin du même `requires`. Un nom d'objet déjà enregistré est ignoré.

Trois cas excluent l'objet entier : la base manque, la base est un objet-bloc (utilisez un bloc dérivé pour cela), ou la classe de base est finale. Une classe chargée par un chargeur de classes qui ne voit pas RDPL est aussi laissée de côté.

#### Exemple : un objet de mod qui garde ses statistiques dans des champs

Certains mods gardent les valeurs d'un objet dans des champs simples, ou dans un matériau que l'objet porte. Un objet dérivé copie l'objet avec ces champs, donc une variante n'a pas besoin de code. Copiez l'objet et utilisez `set` pour donner une valeur aux champs voulus. Les noms ci-dessous sont un exemple : `othermod`, `power_blade` et les noms de champs remplacent ceux d'un vrai mod.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Entrée         | Ce qui change                                                                                       |
| -------------- | --------------------------------------------------------------------------------------------------- |
| `maxDamage`    | Un champ de nombre entier                                                                           |
| `attackDamage` | Un champ décimal                                                                                    |
| `toolMaterial` | Un champ qui contient un matériau d'outil. C'est un enum, donc la chaîne est le nom d'une constante |
| `repairStack`  | Un champ `ItemStack`, écrit `mod:item` ou `mod:item:meta`                                           |

La base garde ses propres valeurs. Placez l'icône de la copie dans `assets/mypack/textures/items/power_blade_plus.png` et son modèle dans `assets/mypack/models/item/power_blade_plus.json`. Une copie n'hérite d'aucune recette ni d'aucune entrée du dictionnaire de minerai de la base, donc donnez-lui les siennes.

#### Blocs dérivés

`<namespace>/blocks/*.json`

Un bloc dérivé est un bloc à part entière qui repose sur le comportement d'un autre bloc. Il fonctionne comme un objet dérivé, avec `block` à la place de `item` : le fichier reçoit une copie de la classe et des champs du bloc de base sous son propre nom de registre, et le bloc de base reste inchangé. Un fichier de `blocks/` qui porte une clé `block` est lu comme un bloc dérivé. Le bloc s'affiche avec les blockstates et les modèles du bloc de base, et l'objet d'un bloc dérivé est une copie de l'objet-bloc de la base sous le même nom de registre, qui montre le modèle de l'objet de base. Une base sans objet donne un bloc dérivé sans objet.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Clé           | Requis | Valeur                                      | Défaut | Rôle                                                                                                                        |
| ------------- | ------ | ------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------- |
| `block`       | oui    | `<mod>:<block>`                             |        | Le bloc à copier. Il doit être enregistré au chargement du bloc dérivé, utilisez donc `requires` pour un mod qui le fournit |
| `set`         | non    | objet liant chemin de champ pointé à valeur | aucun  | Écrit les champs de la copie, comme `set` sur un objet dérivé                                                               |
| `returns`     | non    | objet liant nom de méthode à constante      | aucun  | Fait renvoyer une constante aux méthodes de la copie, comme `returns` sur un objet dérivé                                   |
| `calls`       | non    | objet liant nom de méthode à script         | aucun  | Exécute un script quand le jeu appelle une méthode de la copie, comme `calls` sur un objet dérivé                           |
| `addTo`       | non    | `<fully.qualified.Class>.<member>`          | aucun  | Ajoute le nouveau bloc à une collection statique d'une autre classe, comme `addTo` sur un objet dérivé                      |
| `name`        | non    | texte                                       | aucun  | Le nom affiché. Une entrée `returns` pour `getLocalizedName()` l'emporte sur lui                                            |
| `creativeTab` | non    | nom d'onglet                                | aucun  | L'onglet où il apparaît                                                                                                     |
| `requires`    | non    | tableau d'ids de mods                       | aucun  | Laisse le bloc de côté quand un mod listé n'est pas chargé                                                                  |
| `inherits`    | non    | le fichier du bloc parent                   | aucun  | Reprend les clés du parent. Un `set` de l'enfant remplace celui du parent en entier, il n'est pas fusionné                  |

Les noms de champs et de méthodes, les objets imbriqués et les règles sur ce que la copie n'obtient pas sont ceux d'un objet dérivé, plus haut. Un nom de bloc déjà enregistré est ignoré. Un bloc dérivé n'a pas besoin de fichiers de modèle propres, et une recette ou une entrée de dictionnaire de minerai du bloc de base n'est pas copiée.

Une copie d'un bloc `container` ou détecteur du pack se comporte comme sa base, mais les liens de conteneur ne sont pas repris : ils restent avec la base. Une copie de détecteur déclenche le nom de détecteur de la base. Le journal avertit pour les deux.

`calls` sur un bloc dérivé nomme des méthodes de la classe du bloc par leurs noms d'exécution, avec les types de paramètres quand le nom est surchargé, et chaque valeur est un script, exactement comme sur un objet dérivé. Le bloc ci-dessous répond à un clic droit et règle lui-même sa dureté depuis un script.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Nom    | Ce que le script reçoit                                                                                                                                                                                     |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | Le bloc dérivé                                                                                                                                                                                              |
| `args` | Un tableau JavaScript des arguments de la méthode, dans l'ordre                                                                                                                                             |
| `rdpl` | L'API de script. Son monde est le monde passé en argument (un `World`, ou un `IBlockAccess` qui est un monde) s'il y en a un, sinon la Surface ; son joueur est le joueur passé en argument, le cas échéant |

Le résultat est converti au type de retour de la méthode, et un script qui renvoie `undefined`, qui échoue ou qui renvoie le mauvais type laisse la méthode de base s'exécuter, comme sur un objet dérivé. Le script ne tourne que sur le serveur logique ; un appel fait côté client exécute la méthode de base.

#### Messages du journal

`{}` représente un nom ou une valeur que le journal remplit. Pour un bloc dérivé, les lignes qui commencent par `Derived item {}` commencent par `Derived block {}` à la place.

| Message                                                                                                                   | Signification                                                                                         |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` est absent ou n'est pas un nom d'objet                                                         |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` ou `returns` n'est pas un objet                                                                 |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Une clé de la liste ci-dessus figure sur un objet dérivé                                              |
| `An item named {} is already registered, skipping the pack definition`                                                    | Le nom de registre est déjà pris                                                                      |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | L'objet de base n'existe pas, ajoutez `requires` pour son mod                                         |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | La base est un objet-bloc                                                                             |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La classe de base est finale                                                                          |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | La classe de base vient d'un chargeur que RDPL ne peut pas atteindre                                  |
| `Could not make a class for derived item {}`                                                                              | La classe de la copie n'a pas pu être définie, la trace suit                                          |
| `Derived item {} could not be made, leaving it out`                                                                       | Une autre erreur a arrêté l'objet, la trace suit                                                      |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Une boucle à travers des bases ou des objets réutilisés, chaque objet de la boucle est laissé de côté |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` et une entrée `getItemStackDisplayName` dans `returns` sont tous deux définis                  |
| `{} has no field named {}`                                                                                                | Un chemin dans `set` ne nomme aucun champ                                                             |
| `{} has no method named {}`                                                                                               | Un nom dans `returns` ou `calls` ne correspond à aucune méthode                                       |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Une méthode surchargée a besoin de `name(type,type)`                                                  |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Deux clés `returns` nomment la même méthode                                                           |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | La méthode est refusée : elle est statique, finale, privée, de visibilité paquet, ou ne renvoie rien  |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La constante n'a pas le bon type pour la méthode                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Une pile ou une entrée de registre dans `returns` nomme quelque chose qui n'a jamais été enregistré   |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un objet imbriqué sur une méthode qui prend des paramètres                                            |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Il n'y a aucun objet source à copier                                                                  |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | La méthode est refusée : elle est statique, finale, privée ou de visibilité paquet                    |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | La valeur de `calls` n'est pas un objet avec un seul `script` ou `scriptFile`                         |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Une méthode est nommée dans les deux clés, et seul le script tourne                                   |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Deux clés `calls` nomment la même méthode                                                             |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Le script n'a pas pu se compiler ou a levé une erreur, consigné une fois par méthode                  |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | La valeur ne peut pas être convertie au type de retour de la méthode, consigné une fois par méthode   |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | La méthode a renvoyé null sur la base                                                                 |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | L'appel de la méthode sur la base a échoué                                                            |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | L'écriture d'un champ a échoué, la cause suit                                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Un chemin passe par un champ qui est null                                                             |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Le chemin se termine sur un champ statique                                                            |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un objet imbriqué sur un champ qui est null                                                           |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | La valeur ne convient pas au type du champ, voir le tableau des valeurs                               |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un objet réutilisé n'existe pas à ce chemin                                                           |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Un chemin ou un objet imbriqué entre dans un tableau ou une collection                                |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum autre qu'un matériau, ou un objet `java.`, en objet imbriqué                                  |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un objet imbriqué a une clé autre que `set`, `returns` et `addTo`                                     |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` ou `returns` imbriqué n'est pas un objet                                                     |
| `Could not make a material named {} for derived item {}`                                                                  | La copie du matériau d'outil ou d'armure a échoué                                                     |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` n'a ni classe ni membre                                                                       |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Le membre est introuvable                                                                             |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Le membre n'est pas une collection                                                                    |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Le type d'élément de la collection n'accepte pas l'objet                                              |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` a échoué, par exemple parce que la classe n'existe pas                                        |
| `Registered {} derived item(s) from packs`                                                                                | La ligne de synthèse, avec le nombre d'objets créés                                                   |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | Le bloc de base n'existe pas, ajoutez `requires` pour son mod                                         |
| `A block named {} is already registered, skipping the pack definition`                                                    | Le nom de registre du bloc est déjà pris                                                              |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Le nom de registre d'un bloc dérivé est pris par un objet                                             |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Le bloc de base n'a pas d'objet, donc le bloc dérivé n'en a pas                                       |
| `Registered {} derived block(s) from packs`                                                                               | La ligne de synthèse, avec le nombre de blocs créés                                                   |

### Clés de variantes d'objet

*objets*

| Clé          | Requis              | Valeur                                     | Défaut   | Rôle                                                                                                                                                                                                                                     |
| ------------ | ------------------- | ------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | oui                 | 0 à 15                                     |          | La valeur de métadonnée que revendique cette variante                                                                                                                                                                                    |
| `maxSize`    | non                 | 1 à 64                                     | `64`     | Taille de pile                                                                                                                                                                                                                           |
| `rarity`     | non                 | `common`, `uncommon`, `rare`, `epic`       | `common` | Couleur du nom dans l'infobulle                                                                                                                                                                                                          |
| `healAmount` | nourriture, boisson | entier, demi-cuisses                       | `0`      | Faim restaurée                                                                                                                                                                                                                           |
| `saturation` | nourriture, boisson | flottant                                   | `0.0`    | Saturation restaurée                                                                                                                                                                                                                     |
| `oreDict`    | non                 | liste de noms du dictionnaire des minerais | aucun    | Noms du dictionnaire des minerais sous lesquels cette variante est enregistrée                                                                                                                                                           |
| `potion`     | food, drink         | `potion,duration,amplifier`                | aucun    | Un effet appliqué quand la variante est mangée ou bue. Une quatrième partie, `true`, le rend ambiant. Un effet bénéfique est nommé dans l'infobulle                                                                                      |
| `potions`    | nourriture, boisson | liste d'objets                             | aucun    | Plusieurs effets appliqués lorsque la variante est mangée ou bue, chacun avec `potion` (un nom d'effet), `duration` (en ticks, `200`), `amplifier` (`0`) et `chance` (en pourcentage, `100` ; chaque entrée tire au sort pour elle-même) |

### Armes

*objets*

Un objet peut porter plus loin que les `3.0` blocs du jeu, blesser les créatures autour de sa cible ou parcourir un enchaînement de coups. Les clés se placent dans le fichier de l'objet, à côté de `attackSpeed`. L'exemple omet les autres clés.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` est la portée d'un coup porté avec l'objet dans la main principale, en blocs, au-dessus de `0` et d'au plus `64`. Elle vaut aussi pour le clic droit sur des créatures. Le mode créatif garde sa portée supplémentaire en plus, et un bloc n'est atteint que dans la limite permise par le jeu.

`sweep` blesse les autres créatures autour de la cible quand un coup porte à pleine force, c'est-à-dire au-dessus de 90 % du délai de récupération de l'attaque. Il accepte ces clés :

| Clé      | Requis | Valeur                         | Défaut | Rôle                                                 |
| -------- | ------ | ------------------------------ | ------ | ---------------------------------------------------- |
| `shape`  | non    | `box`, `arc`, `line`, `circle` | `box`  | La forme qui choisit les créatures. Voir plus bas    |
| `reach`  | non    | flottant, de 0.1 à 64          | `3.0`  | Jusqu'où la forme porte, en blocs                    |
| `angle`  | non    | flottant, de 1 à 360           | `90.0` | Pour `arc`, l'ouverture de l'éventail en degrés      |
| `width`  | non    | flottant, de 0.1 à 64          | `1.0`  | Pour `line`, la largeur de la bande en blocs         |
| `damage` | non    | flottant, de 0 à 10            | `0.5`  | La part des dégâts du coup que subit chaque créature |

- `box` est le balayage propre au jeu : les créatures à côté de la cible, à au plus `attackReach` blocs du joueur, celui de l'objet (`3.0` sans lui). Les autres clés sont ignorées.
- `arc` est un éventail devant le joueur, large de `angle` degrés et long de `reach` blocs, pour les créatures à peu près à la hauteur du joueur.
- `line` est une bande large de `width` blocs le long de la ligne de visée du joueur, longue de `reach` blocs.
- `circle` regroupe toutes les créatures à au plus `reach` blocs du joueur, à peu près à sa hauteur, devant ou derrière lui.

`combo` fait parcourir `steps` aux coups portés à au plus `window` ticks d'écart, une étape par coup, et recommence après la dernière :

| Clé      | Requis | Valeur                    | Défaut | Rôle                                                                     |
| -------- | ------ | ------------------------- | ------ | ------------------------------------------------------------------------ |
| `window` | non    | entier, ticks, au moins 1 | `30`   | L'écart maximal entre deux coups qui compte encore comme un enchaînement |
| `steps`  | oui    | liste d'étapes            |        | Une étape par coup. Au moins une                                         |

Chaque étape accepte ces clés :

| Clé      | Requis | Valeur               | Défaut                | Rôle                                                                           |
| -------- | ------ | -------------------- | --------------------- | ------------------------------------------------------------------------------ |
| `damage` | non    | flottant, de 0 à 100 | `1.0`                 | Multiplie les dégâts du coup avant l'armure                                    |
| `sweep`  | non    | objet                | le `sweep` de l'objet | Remplace le `sweep` de l'objet pour ce coup, avec les mêmes clés que ci-dessus |

Seul un coup à pleine force fait avancer un combo ou balaie. Un coup plus faible réinitialise le combo et ne reçoit ni les dégâts de l'étape ni de balayage. La progression est gardée par joueur en mémoire et jamais enregistrée. Se déconnecter, changer d'objet ou laisser s'écouler `window` la réinitialise. Un balayage ne blesse jamais le joueur, la cible, les alliés, les spectateurs ni les supports d'armure marqueurs, et chaque créature subit `damage` fois le coup après le multiplicateur de l'étape. Un coup dont les dégâts de base ne dépassent pas les derniers dégâts de la cible est écarté par la résistance aux dégâts avant l'application du multiplicateur de l'étape, donc une étape ne peut pas l'augmenter ; cela ne concerne que les vitesses d'attaque de 2 ou plus.

`fireSeconds` met la cible en feu pendant autant de secondes à chaque coup de l'objet qui touche, en secondes entières, `0` ou plus. `fireSkips` liste les mobs qu'il ne met jamais en feu, par identifiant ou par type (`"fireSkips": ["#skeleton"]` avec un `finisher` sur les squelettes), et s'écrit `finisher.targets` ; sans `fireSeconds`, il ne fait rien et le journal le signale.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` liste les effets tirés à chaque coup porté. Chaque entrée tire son propre `chance` une fois par coup. La potion va à la cible ; avec un `radius` supérieur à 0, elle va aussi à chaque créature située à moins de autant de blocs de la cible, jamais au joueur, aux coéquipiers, aux spectateurs ni aux supports d'armure marqueurs. `extraDamage` s'ajoute au coup sur la cible et est infligé à part à chacune de ces créatures, si bien que la cible n'est jamais touchée deux fois. Les dégâts de zone ne redéclenchent pas l'objet. `swept` donne aussi la potion à chaque créature blessée par un `sweep`.

| Clé           | Requis | Valeurs                     | Défaut  | Rôle                                                                                                         |
| ------------- | ------ | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `potion`      | non    | identifiant de potion       | aucun   | L'effet à appliquer. À omettre pour les seuls dégâts ; une entrée sans `potion` ni `extraDamage` est ignorée |
| `duration`    | non    | entier, en ticks, 1 ou plus | `100`   | Durée de l'effet                                                                                             |
| `amplifier`   | non    | entier, 0 ou plus           | `0`     | Le niveau de l'effet moins un                                                                                |
| `chance`      | non    | flottant, 0 à 1             | `1.0`   | Chance à chaque coup porté                                                                                   |
| `radius`      | non    | flottant, 0 à 16            | `0`     | `0` ne vise que la cible                                                                                     |
| `extraDamage` | non    | flottant, 0 à 100           | `0`     | Ajouté au coup, et infligé à chaque créature dans le rayon                                                   |
| `swept`       | non    | `true` ou `false`           | `false` | Applique aussi la potion aux créatures blessées par un `sweep`                                               |
| `particles`   | non    | nom de particule            | aucun   | Particules sur chaque créature touchée, vues par tous les clients                                            |
| `sound`       | non    | identifiant de son          | aucun   | Joué une fois à la cible                                                                                     |

`unbreakable` supprime la durabilité de l'objet, si bien qu'il ne s'use jamais et n'affiche aucune barre. `noBlockBreak` empêche qu'un bloc se casse tant que l'objet est tenu dans la main principale, en survie comme en créatif. Les deux fonctionnent sur les objets RDPL et sur les objets dérivés.

`finisher` ajoute un coup de finition après que le coup du jeu a porté. Le coup du jeu reste entier : son recul, son balayage et l'usure de sa durabilité, et le kill reste attribué au joueur, si bien que l'expérience et les drops d'un kill de joueur arrivent comme d'habitude. À la fin du tick serveur, chaque cible encore vivante voit son délai d'invulnérabilité remis à zéro, reçoit la vie et les dégâts du finisher, et est repoussée. Une cible morte, déchargée ou retirée d'ici là est ignorée.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Clé          | Requis | Valeur                                   | Défaut    | Ce qu'elle fait                                                                                                                                                                          |
| ------------ | ------ | ---------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | oui    | liste d'identifiants d'entités           | aucun     | Les mobs qui reçoivent le coup de finition. Listez chaque squelette par identifiant ; les types `#monster`, `#creature`, `#ambient`, `#water_creature` et `#skeleton` fonctionnent aussi |
| `health`     | non    | flottant supérieur à 0                   | aucun     | Règle d'abord la vie de la cible sur cette valeur                                                                                                                                        |
| `damage`     | non    | flottant supérieur à 0                   | aucun     | Inflige ensuite ces dégâts fixes, sans attaquant                                                                                                                                         |
| `damageType` | non    | nom de la source de dégâts               | `generic` | La source de ces dégâts : `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, ou tout autre nom                                               |
| `push`       | non    | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | Une impulsion latérale aléatoire jusqu'à `horizontal` dans un sens ou dans l'autre, et une impulsion vers le haut jusqu'à `vertical`, chacune de 0 à 64                                  |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` fonctionne sur les objets `tool`. Tenir l'usage charge, et le relâcher lance le joueur dans la direction où il regarde, à la mesure de la durée de la charge (jusqu'à `maxTicks`) ; relâcher avant `minTicks` ne fait rien. Charger ralentit la marche, comme le fait tirer à l'arc. `landingSlam` fonctionne sur tout objet portant des clés d'arme : tant que l'objet est tenu dans la main principale, le temps passé en l'air est compté, et à l'atterrissage après au moins `minAirTicks`, chaque créature située à moins de `radius` blocs, sauf le joueur, les coéquipiers, les spectateurs et les supports d'armure marqueurs, subit `damage` fois le temps en l'air sur `fullAirTicks` (au plus 1), reçoit la potion, est repoussée et soulevée. Un simple saut dure environ 12 ticks en l'air, donc gardez `minAirTicks` au-dessus de cette valeur sauf si chaque saut doit frapper. Les deux clés sont indépendantes.

| Clé                        | Requis | Valeurs                    | Défaut | Rôle                                                                                           |
| -------------------------- | ------ | -------------------------- | ------ | ---------------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | non    | entier, 0 ou plus          | `10`   | Ticks de maintien avant qu'un relâchement lance                                                |
| `chargeLeap.maxTicks`      | non    | entier, 1 ou plus          | `40`   | Ticks de maintien pour le lancer complet ; en dessous de `minTicks`, il est porté à `minTicks` |
| `chargeLeap.upward`        | non    | flottant, 0 à 8            | `1.25` | Vitesse vers le haut à pleine charge                                                           |
| `chargeLeap.forward`       | non    | flottant, 0 à 8            | `1.0`  | Vitesse vers l'avant à pleine charge                                                           |
| `chargeLeap.cooldown`      | non    | entier en ticks, 0 ou plus | `0`    | Délai de recharge de l'objet après un lancer                                                   |
| `chargeLeap.onGround`      | non    | `true` ou `false`          | `true` | La charge ne démarre et ne lance que si l'on se tient au sol                                   |
| `landingSlam.radius`       | non    | flottant, 0,5 à 32         | `6`    | Blocs autour du joueur                                                                         |
| `landingSlam.damage`       | non    | flottant, 0 à 1000         | `0`    | Dégâts à plein temps en l'air                                                                  |
| `landingSlam.minAirTicks`  | non    | entier, 1 ou plus          | `5`    | Temps en l'air nécessaire pour un écrasement                                                   |
| `landingSlam.fullAirTicks` | non    | entier, 1 ou plus          | `35`   | Temps en l'air pour les dégâts complets ; en dessous de `minAirTicks`, il est porté à celui-ci |
| `landingSlam.potion`       | non    | identifiant de potion      | aucun  | Effet donné à chaque créature touchée                                                          |
| `landingSlam.duration`     | non    | entier en ticks, 1 ou plus | `100`  | Durée de l'effet                                                                               |
| `landingSlam.amplifier`    | non    | entier, 0 ou plus          | `0`    | Le niveau de l'effet moins un                                                                  |
| `landingSlam.knockback`    | non    | flottant, 0 à 16           | `0`    | Poussée loin du joueur ; la résistance au recul la réduit                                      |
| `landingSlam.lift`         | non    | flottant, 0 à 4            | `0`    | Poussée vers le haut sur chaque créature                                                       |
| `landingSlam.particles`    | non    | nom de particule           | aucun  | Particules aux pieds du joueur, vues par tous les clients                                      |
| `landingSlam.sound`        | non    | identifiant de son         | aucun  | Joué une fois aux pieds du joueur                                                              |

## Fluides

*blocs et objets*

`<namespace>/fluids/*.json`

Le chemin du fichier est le nom de registre du fluide, sauf si `name` le remplace.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Clé           | Requis | Valeur                                        | Défaut                        | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ------ | --------------------------------------------- | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | non    | texte                                         | le nom du fichier             | Le nom de registre du fluide                                                                                                                                                                                                                                                                                                                                                                                         |
| `still`       | non    | chemin de texture                             | eau immobile vanilla          | Texture du fluide immobile                                                                                                                                                                                                                                                                                                                                                                                           |
| `flow`        | non    | chemin de texture                             | eau courante vanilla          | Texture du fluide courant                                                                                                                                                                                                                                                                                                                                                                                            |
| `color`       | non    | couleur hexadécimale                          | aucun                         | Teinte appliquée à ces textures                                                                                                                                                                                                                                                                                                                                                                                      |
| `bucket`      | non    | booléen                                       | `true`                        | `true` : enregistre un seau pour lui. `false` : aucun seau n'est enregistré                                                                                                                                                                                                                                                                                                                                          |
| `luminosity`  | non    | 0 à 15                                        | `0`                           | Lumière émise                                                                                                                                                                                                                                                                                                                                                                                                        |
| `density`     | non    | entier                                        | `1000`                        | Une valeur négative flotte vers le haut, comme un gaz                                                                                                                                                                                                                                                                                                                                                                |
| `temperature` | non    | entier, kelvin                                | `300`                         | L'eau vaut 300, la lave 1300                                                                                                                                                                                                                                                                                                                                                                                         |
| `viscosity`   | non    | entier                                        | `1000`                        | Lenteur d'écoulement. L'eau vaut 1000, la lave 6000                                                                                                                                                                                                                                                                                                                                                                  |
| `gaseous`     | non    | booléen                                       | `false`                       | `true` : traité comme un gaz. `false` : il n'est pas traité comme tel                                                                                                                                                                                                                                                                                                                                                |
| `creativeTab` | non    | nom d'onglet                                  | aucun                         | L'onglet dans lequel apparaît le seau. Le bloc du fluide va dans le même onglet ; un onglet nommé ici qu'aucun fichier ne définit est créé                                                                                                                                                                                                                                                                           |
| `rarity`      | non    | `common`, `uncommon`, `rare`, `epic`          | `common`                      | La rareté du fluide                                                                                                                                                                                                                                                                                                                                                                                                  |
| `overlay`     | non    | chemin de texture                             | aucun                         | Texture dessinée sur un côté du fluide qui s'appuie contre une face pleine, comme du verre                                                                                                                                                                                                                                                                                                                           |
| `fillSound`   | non    | nom de son                                    | le son de remplissage du seau | Joué lorsque le fluide est ramassé. Un son qui n'existe pas est signalé dans le journal et le défaut est utilisé                                                                                                                                                                                                                                                                                                     |
| `emptySound`  | non    | nom de son                                    | le son de vidange du seau     | Joué lorsque le fluide est versé, avec le même repli                                                                                                                                                                                                                                                                                                                                                                 |
| `isFinite`    | non    | booléen                                       | `false`                       | `true` : le fluide dans le monde a une quantité fixe qui s'étale et s'amincit au lieu de couler depuis une source. Parmi les réglages de `block`, seuls `potions`, `quantaPerBlock` et la vitesse d'écoulement s'appliquent, mais les autres règles sous [Flow](#écoulement), [Creatures](#créatures), [Dropped items](#objets-lâchés) et [Reactions](#réactions) ne l'atteignent pas. `false` : un fluide ordinaire |
| `block`       | non    | objet ou `false`                              |                               | `false` : le fluide n'a aucun bloc dans le monde, voir plus bas. Un objet : le bloc de fluide. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (aucun, une liste d'effets donnés à tout ce qui s'y trouve, chacun écrit `potion,duration,amplifier` avec une quatrième partie facultative `true` pour un effet ambiant)                                            |
| `requires`    | non    | liste d'ids de mods ou de namespaces de packs | aucun                         | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                                                                                                                                     |

Un fluide avec `"block": false` n'a aucun bloc dans le monde. Il sert aux réservoirs, aux recettes et aux seaux, et son seau ne peut pas être versé. Ne pas écrire `block`, ou écrire un objet, se comporte comme avant.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

### Écoulement

Les clés d'écoulement se placent dans `block`, à côté de `material`. Une clé absente conserve la valeur propre au fluide, donc un fluide sans aucune de ces clés s'écoule comme aujourd'hui.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Clé           | Requis | Valeur          | Défaut                  | Rôle                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ------ | --------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | non    | int, 1 ou plus  | depuis `viscosity`      | Ticks entre les pas d'écoulement. Prime sur `viscosity`, pour l'écoulement seulement                                                                                                                                                                                                                                                                                                         |
| `spread`      | non    | int, 1 à 15     | depuis `quantaPerBlock` | Blocs qu'une source atteint sur les côtés. Prime sur `quantaPerBlock`. Les versions modernes s'arrêtent à 7 et écrivent un avertissement dans le journal                                                                                                                                                                                                                                     |
| `infinite`    | non    | booléen         | `false`                 | `true` : deux sources à côté d'un bloc qui coule, avec un solide ou une source au-delà, forment une nouvelle source. `false` : elles n'en forment pas                                                                                                                                                                                                                                        |
| `byDimension` | non    | liste de lignes | aucune                  | La première ligne dont `dimensions` correspond, et dont `environments` correspond lorsqu'elle le fixe, l'emporte. Chaque ligne demande `dimensions` et peut fixer `environments`, `flowTicks`, `spread` et `infinite`. Une clé absente revient à la valeur du fluide                                                                                                                         |
| `rain`        | non    | objet           | aucun (désactivé)       | Transforme un bloc qui coule de ce fluide en source tant qu'il pleut dessus, à ciel ouvert, dans un biome où il pleut. Mêmes membres que `rain` dans un fichier de règles de fluide (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), `maxLevel` pouvant aller jusqu'à 15. Fonctionne pour les fluides dont `material` est `water` ou `lava` |
| `infiniteIn`  | non    | objet           | aucun                   | `biomes` et/ou `dimensions` : là où deux sources placées à côté d'un bloc liquide qui coule en créent une nouvelle, même quand `infinite` vaut `false`. Cela s'ajoute à `infinite`, sans jamais le retirer                                                                                                                                                                                   |

### Créatures

Les clés de créatures se placent dans `block.creatures` et s'appliquent aux entités vivantes dans le fluide. Une clé absente conserve ce que le matériau du fluide fait aujourd'hui.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Clé           | Requis | Valeur           | Défaut                                            | Rôle                                                                                                                                                                                                                                                                                                 |
| ------------- | ------ | ---------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | non    | float            | aucun, 4 sur la lave                              | Dégâts à chaque tick `damageEvery`. Sur un matériau lave, définir `damage` ou `fireSeconds` désactive la brûlure de lave intégrée, ces clés décident donc seules                                                                                                                                     |
| `damageEvery` | non    | int, 1 ou plus   | `20`                                              | Ticks entre les coups, comptés sur le compteur de ticks propre à l'entité                                                                                                                                                                                                                            |
| `damageType`  | non    | chaîne           | `generic`                                         | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Sur 1.12.2, tout autre nom crée une source de dégâts de ce nom. Les versions modernes prennent un identifiant de type de dégâts, et un identifiant inconnu écrit une erreur dans le journal et utilise `generic` |
| `fireSeconds` | non    | int, 0 ou plus   | `0`, ou 15 sur la lave                            | Met l'entité en feu pendant ce nombre de secondes. Les entités immunisées au feu l'ignorent                                                                                                                                                                                                          |
| `drown`       | non    | booléen          | `true` sur l'eau, sinon `false`                   | `true` : l'air s'épuise la tête dans le fluide, et la barre d'air s'affiche. `false` : l'air ne s'épuise pas                                                                                                                                                                                         |
| `swim`        | non    | booléen          | `true` sur l'eau, sinon `false`                   | `true` : mouvement de nage. Éteint aussi le feu et remet à zéro la hauteur de chute, comme le fait l'eau. `false` : ni mouvement de nage, ni feu éteint, ni hauteur de chute remise à zéro                                                                                                           |
| `push`        | non    | float, 0 ou plus | la poussée du courant sur l'eau, sinon désactivée | Pousse l'entité le long du courant à cette échelle. `0` désactive                                                                                                                                                                                                                                    |
| `drag`        | non    | float, 0 à 1     | aucun                                             | Multiplie le mouvement de l'entité à chaque tick. `0.6` donne une lenteur de lave sur toute ligne                                                                                                                                                                                                    |

### Objets lâchés

Les clés d'objets se placent dans `block.items` et s'appliquent aux objets lâchés posés dans le fluide. Une clé absente conserve ce que le matériau du fluide fait aujourd'hui.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Clé        | Requis | Valeur                        | Défaut                            | Rôle                                                                                                           |
| ---------- | ------ | ----------------------------- | --------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `burn`     | non    | booléen                       | `true` sur la lave, sinon `false` | `true` : dégâts de brûlure jusqu'à la destruction de l'objet. `false` : aucun dégât de brûlure                 |
| `dissolve` | non    | float, 0 à 1                  | `0`                               | Chance à chaque contrôle que l'objet soit détruit. Un contrôle à chaque tick où l'objet bouge                  |
| `immune`   | non    | liste d'identifiants d'objets | aucune                            | Objets que la brûlure et la dissolution épargnent. La dérive et la flottaison les déplacent toujours           |
| `drift`    | non    | float                         | aucune                            | Poussée supplémentaire le long du courant. Un fluide immobile n'a pas de courant, donc la dérive n'y fait rien |
| `buoyancy` | non    | float                         | aucune                            | Ajoutée au mouvement vers le haut à chaque tick. `0.05` l'emporte sur la gravité                               |

Sur 26.1.2, un objet lâché coule dans un fluide quand aucune clé n'est définie. Voir Notes par version.

### Réactions

Les réactions se placent dans `block.reactions` sous forme de liste de règles. Une règle cherche un bloc ou un fluide touchant le fluide, et modifie quelque chose quand elle en trouve un. Les règles sont essayées dans l'ordre de la liste, et au plus une règle se déclenche par contrôle. Une règle qui rate sa `chance` laisse la suivante essayer.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Les identifiants de blocs de ces exemples sont des noms modernes.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Clé              | Requis | Valeur                                                                         | Défaut    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | ------ | ------------------------------------------------------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | oui    | identifiant de bloc, identifiant de fluide, `#tag` ou une liste de ces valeurs | aucun     | Le bloc ou le fluide recherché. Un identifiant de fluide correspond à sa source et à ses blocs coulants. Une entrée qui ne nomme rien écrit une erreur dans le journal, et une règle sans entrée utilisable est écartée                                                                                                                                                                                               |
| `faces`          | non    | liste de `down`, `up`, `north`, `south`, `west`, `east`                        | les six   | Quelles faces du fluide comptent. La première correspondance dans cet ordre est utilisée                                                                                                                                                                                                                                                                                                                              |
| `chance`         | non    | float, 0 à 1                                                                   | `1`       | Tirée à chaque contrôle. Un échec laisse la règle suivante essayer                                                                                                                                                                                                                                                                                                                                                    |
| `interval`       | non    | int, 20 ou plus                                                                | désactivé | Revérifie un contact établi tous les tant de ticks. Sans elle, une flaque immobile ne réagit pas du tout ; voir les notes plus bas                                                                                                                                                                                                                                                                                    |
| `becomes`        | non    | état de bloc                                                                   | aucun     | Ce que devient le bloc touché                                                                                                                                                                                                                                                                                                                                                                                         |
| `drops`          | non    | booléen                                                                        | `false`   | `true` : le bloc touché lâche ses objets quand `becomes` le remplace. `false` : il ne les lâche pas                                                                                                                                                                                                                                                                                                                   |
| `source`         | non    | état de bloc                                                                   | aucun     | Ce que devient cet emplacement quand il est une source. `minecraft:air` consomme le fluide                                                                                                                                                                                                                                                                                                                            |
| `flowing`        | non    | état de bloc                                                                   | aucun     | Ce que devient cet emplacement quand il coule                                                                                                                                                                                                                                                                                                                                                                         |
| `explosion`      | non    | objet                                                                          | aucun     | Une explosion. `power` (un float au-dessus de 0, requis), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, défaut `touching`). Avec `grief` à `false`, elle blesse les entités et laisse les blocs                                                                                                                                                                                                     |
| `sound`          | non    | identifiant de son                                                             | aucun     | Joué à l'emplacement                                                                                                                                                                                                                                                                                                                                                                                                  |
| `particles`      | non    | nom de particule                                                               | aucun     | Envoyé par le serveur à l'emplacement                                                                                                                                                                                                                                                                                                                                                                                 |
| `function`       | non    | identifiant de fonction ou objet                                               | aucun     | Exécutée à l'emplacement, dans sa dimension, au niveau de permission 2, sans sortie. La forme objet accepte `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs. La fonction s'exécute d'abord, puis le script, avec `pos` et `state` disponibles, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Un script en échec est journalisé et ne change rien |
| `dimensions`     | non    | liste de noms de dimensions                                                    | toutes    | La règle n'est essayée que dans ces dimensions. Mêmes noms que `byDimension`                                                                                                                                                                                                                                                                                                                                          |
| `environments`   | non    | liste de noms d'environnements                                                 | toutes    | La règle n'est essayée que là où l'un de ces environnements est actif pour le fluide. Lorsque `dimensions` est aussi renseigné, les deux doivent correspondre                                                                                                                                                                                                                                                         |
| `respectsClaims` | non    | booléen                                                                        | `false`   | `true` : la réaction ne pose rien dans un claim                                                                                                                                                                                                                                                                                                                                                                       |

Une règle sans aucun de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` est écartée avec une erreur.

Une flaque immobile ne réagit que si une règle définit `interval`. Sans elle, une règle est contrôlée quand le fluide coule, est posé ou qu'un voisin change, ce qui suffit pour un bloc placé contre une flaque. Avec `interval`, le serveur trouve les contacts établis par tick aléatoire et les garde sur une liste de surveillance, en revérifiant chacun tous les `interval` ticks jusqu'à ce que le contact disparaisse. Un contact déjà présent au chargement du monde est trouvé après environ 1365 ticks (68 secondes) en moyenne. Les ticks aléatoires demandent un joueur à proximité, et un `randomTickSpeed` de 0 arrête la recherche. La liste de surveillance n'est pas sauvegardée, la recherche repart donc après un redémarrage.

Les réactions puisent dans un budget qui se remet à zéro à chaque tick : 16 points par chunk et 256 par dimension par défaut, tous deux réglés dans la configuration. Un changement de bloc coûte 1, une fonction 4 et une explosion 16. Un contrôle au-delà du budget est réessayé au tick suivant. Une réaction dont le coût dépasse tout le budget s'exécute seule dans un chunk qui n'a encore rien dépensé. Quand la liste de surveillance est pleine, par défaut 4096 par dimension, le contrôle est abandonné et un avertissement est journalisé une fois par session. La configuration peut relever ou abaisser ces limites.

Les noms qui commencent par `#` sont des tags. Sur les versions modernes, ils correspondent à un tag de bloc, comme `#minecraft:logs`. 1.12.2 n'a pas de tags de blocs : là, `#` lit un nom de dictionnaire de minerais, et une petite table relie les tags vanilla qui en ont un, comme `#minecraft:logs` à `logWood`. Un `#` inconnu journalise une erreur et ne correspond à rien.

### Règles sur l'eau et la lave

`<namespace>/fluid_rules/*.json`

Un fichier ici attache des réactions à l'eau ou à la lave vanilla, sans mixin. Sa clé `fluid` désigne le fluide, `minecraft:water` ou `minecraft:lava`, et `reactions` prend la même liste que le tableau Réactions ci-dessus. Une règle sur un fluide vanilla n'a pas de `interval`, car RDPL n'a pas de minuteur utilisable sur ces fluides. Une règle se déclenche quand un contact se crée ou change, et le mélange propre à l'eau et à la lave de vanilla s'exécute en premier, ce qu'un pack ne peut pas empêcher.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Un fluide de pack n'a pas besoin de ce fichier pour ses propres contacts. Ses `reactions` nomment déjà le fluide vanilla qu'il rencontre.

Avec `rain`, la pluie transforme l'eau peu profonde en sources. Chaque fois que vanilla choisit une colonne pour la neige ou un chaudron dans un morceau chargé près d'un joueur, et qu'il pleut à cet endroit, l'eau qui coule au sommet de cette colonne, à ciel ouvert, peut devenir une source. Quand plusieurs fichiers contiennent `rain`, c'est le premier qui correspond à la colonne qui décide.

Ces règles fonctionnent avec `vanillaClients`. Elles ne concernent que l'état du serveur, donc un client simple n'a besoin de rien du pack. Une règle qui nomme un bloc que le serveur n'enregistre pas est écartée avec son erreur.

| Clé                   | Requis | Valeur                   | Défaut            | Rôle                                                                                                                                                                                                                                           |
| --------------------- | ------ | ------------------------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | non    | objet                    | aucun (vanilla)   | `fluid` doit être `minecraft:water`. Deux sources à côté d'un bloc qui coule en créent une troisième seulement aux endroits listés ; ailleurs, jamais. Clé omise : règle vanilla partout. Les fichiers de lave l'ignorent avec une erreur.     |
| `infinite.biomes`     | non    | liste de textes          | tout biome        | Identifiants de biome, ou `#` suivi d'un type de BiomeDictionary, comme `#OCEAN`.                                                                                                                                                              |
| `infinite.dimensions` | non    | liste de textes          | toute dimension   | Mêmes noms que `byDimension`. Si les deux listes sont données, le lieu doit correspondre aux deux.                                                                                                                                             |
| `rain`                | non    | objet                    | aucun (désactivé) | `fluid` doit être `minecraft:water`. Transforme l'eau qui coule en source tant qu'il pleut dessus, comme décrit plus haut. Les fichiers de lave l'ignorent avec une erreur, et une clé inconnue à l'intérieur écarte l'entrée avec une erreur. |
| `rain.biomes`         | non    | liste de textes          | tout biome        | Comme `infinite.biomes`.                                                                                                                                                                                                                       |
| `rain.dimensions`     | non    | liste de textes          | toute dimension   | Comme `infinite.dimensions`.                                                                                                                                                                                                                   |
| `rain.chance`         | non    | nombre entier, 1 ou plus | 160               | Une colonne sur ce nombre parmi celles choisies se convertit. Plus bas est plus rapide ; 1 convertit chaque colonne choisie.                                                                                                                   |
| `rain.maxLevel`       | non    | nombre entier, 1 à 7     | 4                 | L'eau qui coule, du niveau 1 jusqu'à ce niveau, se convertit. Le niveau 1 touche une source et 7 est le bord le plus fin. L'eau qui tombe ne se convertit jamais.                                                                              |
| `rain.minHeight`      | non    | nombre entier            | aucune            | Y le plus bas où le bloc d'eau peut se trouver.                                                                                                                                                                                                |
| `rain.maxHeight`      | non    | nombre entier            | aucune            | Y le plus haut où le bloc d'eau peut se trouver.                                                                                                                                                                                               |
| `rain.seaLevel`       | non    | true ou false            | `false`           | `true` : seule l'eau au niveau de la mer du monde ou en dessous se convertit. `false` : l'eau se convertit à toute hauteur.                                                                                                                    |
| `rain.inClaims`       | non    | true ou false            | `true`            | `true` : l'eau à l'intérieur d'un claim se convertit comme les autres. `false` : l'eau à l'intérieur d'un claim ne se convertit jamais.                                                                                                        |

### Notes par version

- **Portée.** 1.12.2 accepte un `spread` jusqu'à 15. Les versions modernes s'arrêtent à 7 et écrivent un avertissement, car leur niveau de fluide ne tient que 8 quantités.
- **Objets dans la lave.** Sur 1.12.2, un objet lâché dans un fluide au matériau lave brûle et rebondit avec le son de brûlure. Sur les versions modernes, il ne rebondit pas.
- **Objets qui coulent.** Sur 1.12.2 et 26.1.2, un objet lâché coule dans un fluide quand aucune clé n'est définie. Sur 1.20.1, 1.21.1 et 26.2, il flotte lentement. `buoyancy` rend toutes les lignes identiques.
- **Clés de mouvement.** `drag`, `drift` et `buoyancy` sont appliquées par le mod sur chaque ligne, et non par le code de fluides du jeu. `push` l'est aussi sur 1.12.2, et règle le courant du fluide sur les versions modernes. Un client avec un autre pack est repoussé en arrière, comme avec tout contenu qui ne correspond pas.
- **Fluides de lave et mouvement.** Sur 1.12.2, un fluide de lave déplace les créatures avec la physique de la lave, ou comme sur terre dès qu'une clé de créature ou d'objet remplace sa combustion. Sur les versions modernes, les créatures se déplacent dans tout fluide autre que l'eau avec la physique de l'eau.
- **Vue dans le fluide.** La tête dans un fluide, un matériau lave brouille la vue à environ un bloc, et tout autre matériau à environ 20. La superposition sous l'eau s'affiche quand `drown` est actif, ou sur un matériau eau quand `drown` est omis.

## Matériaux, onglets, sons, dictionnaire des minerais

*blocs et objets*

`<namespace>/materials/*.json`

Le chemin du fichier est le nom du matériau, qu'un objet outil ou armure nomme ensuite dans `material`.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Clé              | Requis | Valeur                     | Défaut                  | Rôle                                                                                                                                                                   |
| ---------------- | ------ | -------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | non    | entier, 0 ou plus          | `1`                     | Niveau de l'outil. 0 bois, 1 pierre, 2 fer, 3 diamant ; les niveaux supérieurs minent les blocs des mods, ou les blocs du pack, qui en demandent davantage             |
| `durability`     | non    | entier                     | `250`                   | Utilisations avant qu'il ne casse                                                                                                                                      |
| `efficiency`     | non    | flottant                   | `6.0`                   | Vitesse de minage. Le diamant vaut 8                                                                                                                                   |
| `damage`         | non    | flottant                   | `2.0`                   | Bonus de dégâts d'attaque                                                                                                                                              |
| `enchantability` | non    | entier                     | `14`                    | Qualité des enchantements. L'or vaut 22                                                                                                                                |
| `repairItem`     | non    | nom d'objet, ou `#oreName` | aucun                   | Ce qui le répare dans une enclume. Une valeur commençant par `#` est un nom du dictionnaire des minerais : tout objet enregistré sous ce nom le répare (`#netherStar`) |
| `reduction`      | non    | liste de quatre entiers    |                         | Points d'armure, dans l'ordre bottes, jambières, plastron, casque                                                                                                      |
| `toughness`      | non    | flottant                   | `0.0`                   | Robustesse de l'armure, comme celle du diamant                                                                                                                         |
| `equipSound`     | non    | nom de son                 | `item.armor.equip_iron` | Son quand l'armure est enfilée                                                                                                                                         |
| `armorTexture`   | non    | préfixe de texture         | le nom du fichier       | La texture de l'armure portée                                                                                                                                          |
| `requires`       | non    | liste de chaînes           | aucun                   | Identifiants de mods, namespaces de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                              |

### Onglets créatifs

*matériaux, onglets, sons, dictionnaire des minerais*

`<namespace>/tabs/*.json`

Le chemin du fichier est le nom de l'onglet, sauf si `label` le remplace, et les blocs, les objets et les fluides le nomment dans `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Clé        | Requis | Valeur           | Défaut            | Rôle                                                                                                                                                      |
| ---------- | ------ | ---------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | non    | texte            | le nom du fichier | L'identifiant de l'onglet : les blocs et objets le nomment dans `creativeTab`, et le nom affiché vient de `itemGroup.<label>` dans les fichiers de langue |
| `icon`     | non    | nom d'objet      | aucun             | L'objet affiché sur l'onglet                                                                                                                              |
| `requires` | non    | liste de chaînes | aucun             | Identifiants de mods, namespaces de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                 |

Les onglets ne sont lus qu'une fois au démarrage du serveur : un changement exige un redémarrage. Ni `/rdpl reload` ni `/rdplserver reload` ne les relisent.

### Sons

*matériaux, onglets, sons, dictionnaire des minerais*

`<namespace>/sounds/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

Un fichier ici enregistre un événement sonore portant le nom du fichier, et son contenu n'est pas lu. L'audio vient du `assets/<namespace>/sounds.json` du pack, au format vanilla, fournissez donc les deux.

Les sons ne sont lus qu'une fois au démarrage du serveur : un changement exige un redémarrage. Ni `/rdpl reload` ni `/rdplserver reload` ne les relisent.

### Dictionnaire des minerais

*matériaux, onglets, sons, dictionnaire des minerais*

`<namespace>/oredict/*.json`

Le nom du fichier est à vous de choisir, seul le dossier est lu, et plusieurs fichiers se cumulent.

Ajoute des noms du dictionnaire des minerais à des objets qui existent déjà. Chaque clé est un nom du dictionnaire des minerais et sa valeur les objets enregistrés sous ce nom : un fichier n'a donc aucune clé fixe propre. Les blocs et objets d'un pack nomment les leurs dans le `oreDict` de la variante à la place.

Une clé commençant par `-` retire au lieu d'ajouter : `"-ingotCopper": ["thermalfoundation:material:128"]` retire cet objet du nom, et `["*"]` vide le nom. Les recettes qui utilisaient le nom cessent aussitôt de reconnaître l'objet, ce qui est le but. Un nom que rien n'enregistre est refusé avec une erreur, de même qu'un objet que le nom ne porte pas. Une entrée enregistrée pour toutes les métadonnées, comme vanilla enregistre `plankWood`, est retirée entièrement quelle que soit la métadonnée que vous nommez, et le journal le signale ; nommez-la avec `:*` pour dire la même chose explicitement.

**Copie par motif.** Un fichier avec une clé `tag` ne liste pas de noms. Il ajoute chaque objet dont le nom d'enregistrement correspond à un motif à un seul nom du dictionnaire des minerais, si bien qu'un pack peut remplir un nom sans lister chaque membre. Les autres clés de ce fichier ne sont pas lues comme des noms du dictionnaire des minerais.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Clé        | Requis | Valeur                           | Défaut | Rôle                                                                                                                                                                                                                                                                                                                   |
| ---------- | ------ | -------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | oui    | nom du dictionnaire des minerais |        | Le nom qui reçoit les objets. Un nom avec deux-points, comme `forge:ingots/copper`, est transformé en nom du dictionnaire des minerais là où il existe. Sinon le journal dit qu'il n'a pas de nom du dictionnaire des minerais sur cette version, et le fichier est ignoré                                             |
| `matches`  | oui    | expression régulière             |        | Un motif Java testé par une recherche contre le nom d'enregistrement de chaque objet, écrit `namespace:path`, si bien qu'il correspond n'importe où dans le nom, sauf s'il commence par `^` ou finit par `$`. Un fichier sans motif, ou dont le motif n'est pas une expression valide, est ignoré et le journal le dit |
| `from`     | non    | nom du dictionnaire des minerais | aucun  | Copie seulement depuis les objets déjà enregistrés sous ce nom, avec les métadonnées qu'ils y portent. Sans lui, chaque objet du jeu est testé et chaque correspondance rejoint `tag` pour toutes les métadonnées. Un nom `from` sans membre journalise une erreur et ne copie rien                                    |
| `requires` | non    | liste de chaînes                 | aucun  | Identifiants de mods, namespaces de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                                                                                                                                                                              |

La copie a lieu une seule fois, après que chaque mod a enregistré ses objets et après l'application des fichiers simples ci-dessus. Un motif qui ne correspond à rien est journalisé comme avertissement, et le fichier ne fait rien. `content.oreDictionary` dans la configuration désactive tout le dossier.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Clé                                 | Requis | Valeur                 | Défaut | Rôle                                                                                  |
| ----------------------------------- | ------ | ---------------------- | ------ | ------------------------------------------------------------------------------------- |
| un nom du dictionnaire des minerais | oui    | liste de noms d'objets |        | Les objets enregistrés sous ce nom. Métadonnée en troisième partie, `"mypack:ruby:1"` |
| un nom commençant par `_`           | non    | n'importe quoi         |        | Ignoré, de sorte qu'un fichier peut contenir une note pour lui-même                   |

Le dictionnaire des minerais n'est lu qu'une fois au démarrage du serveur : un changement exige un redémarrage. Ni `/rdpl reload` ni `/rdplserver reload` ne le relisent.

## Surcharges de propriétés

*blocs et objets*

`<namespace>/overrides/<target>/<name>.json`

Le chemin nomme la cible : tout ce qui suit `overrides/` est le namespace et le nom du bloc, de l'objet ou du type de potion modifié.

Partout ailleurs, un pack remplace un fichier ou en ajoute un. Une surcharge ne fait ni l'un ni l'autre : elle modifie les propriétés d'un bloc, d'un objet ou d'un type de potion qui existe déjà, vanilla ou modé, sans toucher à aucun de ses fichiers. Le chemin nomme la cible : `overrides/minecraft/stone.json` modifie donc `minecraft:stone`, et `overrides/tconstruct/<name>.json` modifie de la même façon le bloc de ce mod.

Un fichier de surcharge peut prendre un sélecteur à la place d'un chemin : `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Avec un sélecteur, le chemin ne désigne plus la cible, il ne fait que nommer le fichier. Les clés d'objet atteignent alors chaque objet sélectionné, les clés de bloc chaque bloc sélectionné et les [clés de fluide](#propriétés-des-fluides) chaque fluide sélectionné. Les entrées du sélecteur prennent les formes des sélecteurs d'objet : ids, `ns:*`, `ns:id:meta`, `#ore` et `@tab:<name>`. `effects` reste réservé au chemin et est ignoré avec une erreur dans un fichier à sélecteur. `weight` se fonde sur l'id propre de chaque objet, il fonctionne donc aussi avec les sélecteurs.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Propriétés des blocs

*surcharges de propriétés*

Chaque clé est facultative et un fichier ne modifie que ce qu'il nomme : un fichier à `overrides/minecraft/stone.json` ne contenant que `hardness`, `light` et `soundType` rend la pierre presque instantanée à miner, lumineuse, et lui donne le son du verre. Un fichier porte ensemble des clés de bloc, d'objet et de potion. Celles-ci s'appliquent quand la cible est un bloc :

| Clé             | Valeur                        | Rôle                                                                                                                                                                                                                                                                                                                     |
| --------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | flottant                      | Temps de minage, le même chiffre qu'accepte une définition de bloc                                                                                                                                                                                                                                                       |
| `resistance`    | flottant                      | Résistance aux explosions                                                                                                                                                                                                                                                                                                |
| `slipperiness`  | flottant                      | `0.6` est le sol ordinaire, `0.98` la glace                                                                                                                                                                                                                                                                              |
| `light`         | `0` à `15`                    | Lumière émise                                                                                                                                                                                                                                                                                                            |
| `lightOpacity`  | `0` à `255`                   | Quantité de lumière que le bloc arrête                                                                                                                                                                                                                                                                                   |
| `soundType`     | l'un des types de son         | Sons de pas, de placement et de destruction                                                                                                                                                                                                                                                                              |
| `harvestTool`   | classe d'outil                | Ce qui le mine ; `harvestToolLevel`, `0` par défaut, fixe le niveau                                                                                                                                                                                                                                                      |
| `flammability`  | entier                        | Facilité avec laquelle il brûle ; `fireSpread`, `5` par défaut, facilité avec laquelle le feu l'atteint                                                                                                                                                                                                                  |
| `blocksSpawns`  | objet                         | Fait en sorte que le bloc arrête l'apparition naturelle autour de lui, avec les mêmes `radius`, `mobs` et `entities` qu'un [bouclier de spawn](03-blocks-and-items-1.md#boucliers-contre-les-apparitions-et-la-météo) de définition de bloc. Un bouclier que fixe la définition propre du bloc est remplacé par celui-ci |
| `blocksWeather` | objet                         | Fait en sorte que le bloc retienne la pluie et la neige autour de lui, avec le même `radius` qu'un [bouclier météo](03-blocks-and-items-1.md#boucliers-contre-les-apparitions-et-la-météo) de définition de bloc. Un bouclier que fixe la définition propre du bloc est remplacé par celui-ci                            |
| `randomTick`    | objet                         | Le bloc se transforme en un autre bloc à son tick aléatoire, avec les mêmes `becomes`, `chance` et `sound` qu'un [`randomTick`](03-blocks-and-items-1.md#clés-de-fichier) de définition de bloc. Le tick aléatoire propre au bloc, s'il en a un, s'exécute toujours en premier                                           |
| `collision`     | `false` ou six nombres, 0 à 1 | Remplace ce contre quoi les entités butent, écrit comme le [`collision`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc. `false` les laisse traverser. Fonctionne sur les blocs qui construisent leurs propres boîtes, comme les clôtures, les escaliers et les vitres                               |
| `speedFactor`   | nombre, 0 ou plus             | À chaque tick passé sur le bloc par une entité, sa vitesse est multipliée par cette valeur, comme le [`speedFactor`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc                                                                                                                                  |
| `jumpFactor`    | nombre, 0 ou plus             | Multiplie le saut d'un mob ou d'un joueur qui saute depuis le bloc, comme le [`jumpFactor`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc                                                                                                                                                           |
| `creativeTab`   | nom d'onglet                  | Déplace le bloc vers cet onglet                                                                                                                                                                                                                                                                                          |

### Propriétés des objets

*surcharges de propriétés*

Et celles-ci quand la cible est un objet :

| Clé              | Valeur                                                      | Rôle                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ----------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` à `64`                                                  | Taille de pile                                                                                                                                                                                                                                                                                                                     |
| `maxDamage`      | entier                                                      | Durabilité                                                                                                                                                                                                                                                                                                                         |
| `containerItem`  | nom d'objet                                                 | Laissé dans la grille d'artisanat, comme le fait un seau                                                                                                                                                                                                                                                                           |
| `food`           | objet                                                       | Rend l'objet comestible, voir ci-dessous                                                                                                                                                                                                                                                                                           |
| `weight`         | nombre à partir de 0                                        | Poids porté d'un de ces objets (pour un bloc, celui de son objet), dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                  |
| `fireResistant`  | `true` ou `false`                                           | L'objet lâché ne brûle pas dans le feu ni dans la lave. Remplace la valeur de l'objet du pack pour cette seule clé                                                                                                                                                                                                                 |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat | Remplace le `rarity` de l'objet du pack pour cette seule clé. Il l'emporte sur le `rarity` propre à chaque variante. Un nom inconnu est signalé dans le journal et l'objet devient `common`                                                                                                                                        |
| `rarityWhen`     | liste d'objets                                              | Rareté selon les données ou les métadonnées de la pile, écrite comme la [rareté d'un fichier d'objet](#clés-de-fichier-dobjet). Ces entrées sont essayées avant celles de l'objet du pack                                                                                                                                          |
| `glint`          | `true` ou `false`                                           | Force le reflet d'enchantement à être affiché ou non                                                                                                                                                                                                                                                                               |
| `full3d`         | `true` ou `false`                                           | Tenu comme un outil (`true`) ou comme un objet simple (`false`)                                                                                                                                                                                                                                                                    |
| `enchantability` | entier, 0 ou plus                                           | Qualité des enchantements qu'une table lui donne, sur tout objet. L'or vaut 22                                                                                                                                                                                                                                                     |
| `creativeTab`    | nom d'onglet                                                | Déplace l'objet vers cet onglet                                                                                                                                                                                                                                                                                                    |
| `harvestLevels`  | objet classe d'outil vers niveau                            | Fixe le niveau de récolte de l'objet pour chaque classe d'outil qu'il nomme, comme `pickaxe`                                                                                                                                                                                                                                       |
| `attributes`     | objet                                                       | Remplace le `attributes` de l'objet du pack pour cette seule clé. Prend les mêmes formes qu'un fichier d'objet : `{"generic.attackDamage": 4}`, ou la forme longue avec `amount`, `operation` (`0` à `2`) et `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sans `slot`, l'emplacement naturel de l'objet sert |
| `repair`         | `false`, ou un id d'objet, `ns:id:meta`, `#ore` ou `*`      | Remplace le `repair` de l'objet du pack pour cette seule clé. `false` refuse la réparation à l'enclume. `true` ou une chaîne vide est signalé dans le journal et laisse la réparation intacte                                                                                                                                      |

Un nom qui est à la fois un bloc et un objet, et c'est le cas de l'objet de tout bloc plaçable, prend les deux groupes depuis un seul fichier :

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

À `overrides/minecraft/planks.json`, cela fait casser les planches à peu près aussi vite que la terre et permet de les manger. `food` accepte `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false` ; `true` permet de manger avec une barre de faim pleine) et `effects`, dont les entrées s'écrivent exactement comme celles d'un type de potion. Un objet qui est déjà de la nourriture prend de nouveaux `heal`, `saturation` et `alwaysEdible` ; `effects` n'est pas géré sur un tel objet, et le journal le signale. Quand l'objet comestible place un bloc, visez le ciel pour manger, puisque viser un bloc le place : c'est l'ordre d'utilisation de vanilla, pas un bogue.

### Propriétés des fluides

*surcharges de propriétés*

Un fichier avec une liste `fluids` modifie des fluides déjà existants. La liste contient des noms de fluides, ou `*` pour tous les fluides, et ces clés ne s'appliquent que dans un tel fichier :

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Clé               | Valeur                                 | Ce qu'elle fait                                                                     |
| ----------------- | -------------------------------------- | ----------------------------------------------------------------------------------- |
| `temperature`     | entier, en kelvin                      | La température du fluide                                                            |
| `density`         | entier                                 | Une valeur négative fait remonter le fluide                                         |
| `viscosity`       | entier                                 | Plus la valeur est élevée, plus il s'écoule lentement                               |
| `luminosity`      | `0` à `15`                             | Lumière émise                                                                       |
| `gaseous`         | `true` ou `false`                      | Indique s'il est traité comme un gaz                                                |
| `color`           | couleur hexadécimale                   | Teinte du fluide                                                                    |
| `rarity`          | `common`, `uncommon`, `rare` ou `epic` | La rareté du fluide                                                                 |
| `unlocalizedName` | texte                                  | Le nom sous lequel le fluide est affiché, lu depuis la clé de langue `fluid.<text>` |

### Effets des types de potions

*surcharges de propriétés*

`effects` au niveau supérieur du fichier réécrit d'un coup la liste d'effets d'un type de potion :

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

À `overrides/minecraft/swiftness.json`, la potion de rapidité accorde désormais la lévitation. Chaque entrée accepte `potion` (requis), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) et `showParticles` (`true`), comme dans `potion_types/`, et la liste ne peut pas être vide.

### Autres mods, rechargements et limites

*surcharges de propriétés*

Une cible que possède un autre mod doit porter ce mod dans `requires`, pour que le fichier soit ignoré discrètement quand le mod n'est pas installé au lieu d'être signalé comme cible manquante :

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Les surcharges sont actives en direct. Les valeurs d'origine sont mémorisées avant la première modification : désactiver le pack et lancer `/rdpl reload` rétablit donc tout comme c'était, sans redémarrage ; la même chose se produit à chaque entrée dans un monde. Un fichier par cible : quand deux packs surchargent la même chose, le fichier du pack le plus tardif remplace entièrement celui du précédent, et le journal le signale.

Cela vaut aussi pour `randomTick` : une règle ajoutée ou retirée par un rechargement prend effet aussitôt, dans les chunks déjà chargés comme dans les nouveaux.

Deux limites à connaître. Un bloc ou un objet dont le propre code calcule une propriété ignore le champ qui la sous-tend : la surcharge s'applique mais ne change rien ; vanilla ne le fait que pour la résistance aux explosions des escaliers, mais les mods sont libres de le faire n'importe où. Et les objets rendus comestibles ne fonctionnent que sur des objets sans comportement de clic droit propre : un objet qui fait déjà quelque chose quand on l'utilise continue de le faire.

Les surcharges exigent le pack côté client comme côté serveur, puisque la vitesse de minage, la lumière et le fait de manger se passent tous sur l'écran du joueur : elles ne conviennent donc pas aux packs côté serveur. `overrides` dans la catégorie de configuration `content` désactive entièrement le dossier.

**Ce que recharge `/rdplserver reload`.** Ces dossiers sont relus dans un monde en cours : `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (les groupes, pas la passe du générateur de monde qui remplace des blocs), `raids`, `ranks`, `fluids` (les règles de fluides vanilla), `orders`, `disabled` (quels objets et blocs sont masqués ou bloqués, pas les recettes déjà retirées), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` et les butins de mobs. Un gestionnaire dont la condition ne devient vraie qu'à la suite d'un changement de pack est enregistré à la fin du rechargement. Vider `weights` efface l'affichage des poids sur tous les clients à la fois.

**Ce qui exige encore un redémarrage.** `materials`, `tabs`, `sounds`, `oredict`, les fichiers de blocs et d'objets de conteneur, de portway et d'amélioration, `entities` (variantes d'entités), les données des gates d'échange, les remplacements de blocs de dureté dans la génération du monde, les recettes que des fichiers désactivés ont déjà retirées et le générateur peuplé, tout ce qui se trouve sous `worldgen`, et les fichiers `celestial`, `dimensions` et de station. Modifier l'un de ces éléments puis recharger ne fait rien tant que le serveur n'a pas redémarré.

## Groupes de dureté

*blocs et objets*

`<namespace>/hardness/*.json`

Le chemin du fichier nomme le groupe dans le journal et rien d'autre ne le lit : plusieurs fichiers se cumulent donc.

Donne à un groupe de blocs un multiplicateur de temps de minage, tiré par position de bloc. Le bloc lui-même n'est jamais modifié : rien n'est enregistré, rien n'est écrit dans le monde, et un monde ouvert sans le pack est du vanilla ordinaire.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Minage et explosifs

*groupes de dureté*

| Clé               | Requis | Valeur                                        | Défaut          | Rôle                                                                                                                                                                                                                                                                                                    |
| ----------------- | ------ | --------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | oui    | liste de noms de blocs ou d'objets            |                 | Le groupe. Les mêmes trois formes qu'un `replace` de worldgen                                                                                                                                                                                                                                           |
| `except`          | non    | liste de noms de blocs ou d'objets            | aucun           | Retirés du groupe, quoi que dise `blocks`                                                                                                                                                                                                                                                               |
| `miningTime`      | non    | nombre, ou objet avec `min` et `max`          | `1.0`           | Combien de fois plus longtemps le bloc met à casser, pour un joueur comme pour un mob `digs`                                                                                                                                                                                                            |
| `blastResistance` | non    | nombre, ou objet avec `min` et `max`          | `1.0`           | Multiplie la résistance aux explosions du bloc                                                                                                                                                                                                                                                          |
| `buckets`         | non    | 1 à 256                                       | `10`            | En combien de paliers la plage est divisée                                                                                                                                                                                                                                                              |
| `minHeight`       | non    | entier                                        | `0`             | En dessous, le tirage donne le palier le plus dur                                                                                                                                                                                                                                                       |
| `maxHeight`       | non    | entier                                        | `255`           | Au-dessus, le tirage donne le palier le plus dur                                                                                                                                                                                                                                                        |
| `unbreakable`     | non    | booléen                                       | `false`         | `true` : aucun joueur en survie ou en aventure et aucun mob `digs` ne peut casser les blocs du groupe, quelle que soit la valeur de `miningTime`. Le mode créatif les casse encore, et les explosions dépendent toujours de `blastResistance`. `false` : ils se cassent au rythme que fixe `miningTime` |
| `field`           | non    | objet                                         | voir ci-dessous | La forme en amas que prend le tirage                                                                                                                                                                                                                                                                    |
| `requires`        | non    | liste d'ids de mods ou de namespaces de packs | aucun           | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                        |

Un nombre seul donne à chaque bloc du groupe le même multiplicateur, et rien n'est tiré. Un `min` et un `max` tirent par position : `max` là où le champ est vide, `min` au centre d'un amas, et les paliers intermédiaires sont déterminés par `buckets`.

### Minage en aventure et déblocages

*groupes de dureté*

| Clé           | Requis | Valeur           | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------- | ------ | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | non    | booléen          | `false` | `true` : le bloc reste en place lorsqu'il est épuisé : le butin, l'expérience, l'usure de l'outil et le son de cassure se produisent tous, et le bloc est toujours là pour être miné de nouveau, si bien que le groupe forme un filon sans fin au rythme que fixe `miningTime`. L'événement de script `block_break` se déclenche d'abord, avant tout butin, et un script qui l'annule arrête le minage sans rien lâcher. Le mode créatif le retire comme toujours. `false` : le bloc est épuisé comme d'habitude |
| `adventure`   | non    | objet            | aucun   | Qui peut casser le groupe en mode aventure, où rien ne se casse autrement. `tools` énumère les objets dont l'un doit être en main, vide pour n'importe quel objet tenu ; `teams`, `players` et `entities` disent qui, une équipe par son nom, un joueur par son nom, un mob par son identifiant d'entité pour la tâche `digs`, et les trois vides signifient quiconque a l'outil. Survie et créatif ne sont pas touchés                                                                                          |
| `advancement` | non    | `namespace:path` | aucun   | Le groupe ne compte pour un joueur qu'une fois qu'il a obtenu ce progrès. Deux groupes peuvent nommer le même bloc, l'un avec un progrès et l'autre sans, et celui qui est débloqué l'emporte ; un joueur qui ne l'a pas obtient le groupe simple, ou vanilla s'il n'y en a pas. Les mobs n'ont aucun progrès : un groupe conditionné n'atteint donc jamais une tâche `digs`, et la résistance aux explosions et le tirage de texture, qui n'appartiennent à aucun joueur, viennent du groupe simple             |
| `becomes`     | non    | objet            | aucun   | Les blocs du groupe se transforment en un autre bloc, dans tout le monde, dès qu'un joueur obtient `advancement` : `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Chaque chunk chargé est balayé aussitôt, un chunk chargé plus tard est balayé à son arrivée, et un chunk créé plus tard est balayé juste après la mise en place de son minerai : l'ancien bloc a donc disparu pour de bon. Donnez au nouveau bloc un groupe à lui pour changer sa façon d'être miné                     |

### Qui et où

*groupes de dureté*

| Clé                                                                                                     | Obligatoire | Valeur                                        | Défaut  | Effet                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | non         | comme dans un verrou de recette               | aucun   | La position qu'un joueur doit avoir pour que le groupe compte pour lui, vérifiée comme pour un verrou de recette et avec `advancement` lorsque les deux sont renseignés. Les mobs n'ont aucune position : un tel groupe n'atteint donc jamais une tâche `digs`                                                                                                          |
| `dimensions`                                                                                            | non         | liste d'identifiants ou de noms de dimensions | toutes  | Le groupe ne compte que dans ces dimensions, ou partout sauf dedans lorsque `dimensionsAreBlacklist` est à `true`. Mêmes noms que `byDimension` d'un fluide, et les identifiants numériques fonctionnent aussi. La vitesse de minage, la résistance aux explosions et le tirage de texture suivent tous cette liste, et ailleurs `becomes` laisse les blocs tranquilles |
| `dimensionsAreBlacklist`                                                                                | non         | booléen                                       | `false` | `true` : `dimensions` nomme les dimensions à éviter. `false` : il nomme les seules dimensions à utiliser                                                                                                                                                                                                                                                                |
| `environments`                                                                                          | non         | liste de noms d'environnements                | tous    | La règle ne compte que là où l'un de ces environnements est actif au bloc. Quand `dimensions` est aussi défini, les deux doivent correspondre. La vitesse de minage, la résistance à l'explosion et le tirage de texture suivent tous cette règle                                                                                                                       |

La résistance à l'explosion et le tirage de texture n'appartiennent à aucun joueur, si bien qu'un groupe où un joueur a un statut ne les donne jamais.

### Le champ

*groupes de dureté*

Le tirage n'est pas fait pour chaque bloc entièrement isolément, sans quoi dur et mou ne seraient que du bruit pur, sans forme. `field` décide de la forme qu'il prend, et `type` choisit entre deux façons d'y parvenir.

```json
{
  "field": { "type": "speckle" }
}
```

| Clé    | Requis | Valeur                | Défaut    | Rôle                                   |
| ------ | ------ | --------------------- | --------- | -------------------------------------- |
| `type` | non    | `speckle` ou `seeded` | `speckle` | Lequel des deux ci-dessous est utilisé |

#### speckle

*le champ*

Chaque bloc tire son propre palier, et un bloc situé à une face de distance peut lui transmettre un palier plus faible. Cela donne des mouchetures denses et fines, la plupart d'un seul bloc, avec çà et là un amas plus grand là où elles se rejoignent. C'est le plus proche des deux de la sensation de minage du mod dont celui-ci s'inspire.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Clé       | Requis | Valeur                      | Défaut                                 | Rôle                                                                                                                  |
| --------- | ------ | --------------------------- | -------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `chances` | non    | liste d'entiers, pour mille | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Fréquence à laquelle un bloc démarre à chaque palier, le plus mou en dernier. Tout le reste est le palier le plus dur |
| `spread`  | non    | 0.0 à 1.0                   | `0.15`                                 | Fréquence à laquelle un palier se transmet au bloc voisin, d'un palier plus faible ou de trois                        |

La liste se lit du plus mou en dernier : l'entrée finale est donc le palier le plus mou et la première est un cran au-dessus du plus dur. Les nombres ci-dessus font 190 pour mille au total : environ huit blocs sur dix ne tirent aucun palier et partent donc du palier le plus dur. `spread` en remonte quelques-uns, de sorte qu'un peu plus de sept sur dix restent au palier le plus dur et les autres sont dispersés parmi les paliers plus mous.

#### seeded

*le champ*

Des germes sont posés sur un réseau calculé à partir du monde et de la position, et le palier d'un bloc dépend de sa proximité avec le plus proche. Cela donne des amas moins nombreux, plus grands et plus ronds, qui se fondent les uns dans les autres, et qui peuvent pousser des bras.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Clé        | Requis | Valeur          | Défaut | Rôle                                  |
| ---------- | ------ | --------------- | ------ | ------------------------------------- |
| `cell`     | non    | entier, blocs   | `8`    | Distance entre les germes             |
| `seeds`    | non    | 1 à 4           | `1`    | Germes par cellule                    |
| `reach`    | non    | flottant, blocs | `3.0`  | Jusqu'où porte l'influence d'un germe |
| `arms`     | non    | 0 à 6           | `0`    | Bras rayonnant depuis chaque germe    |
| `armReach` | non    | flottant, blocs | `0.0`  | Jusqu'où portent les bras             |

Sans `arms`, les amas sont ronds. Donner des bras à un germe en fait un nœud à vrilles, et les bras de nœuds voisins se tendent les uns vers les autres, ce qui donne un filon plutôt qu'une boule. Gardez `reach` au-dessus de la moitié de `cell`, sans quoi les amas ne peuvent pas se toucher et vous obtenez des boules séparées sans rien entre elles.

### L'afficher

*groupes de dureté*

Le multiplicateur est invisible en soi. Pour qu'un joueur voie quels blocs sont durs, donnez au bloc un état de bloc avec une variante par palier, toutes de même poids, listées du plus dur au plus mou :

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft choisit déjà une variante d'après la position d'un bloc, et un groupe de dureté lui transmet le palier à la place : la texture et le multiplicateur concordent donc toujours.

Trois choses doivent être justes, et aucune ne s'annonce quand elle ne l'est pas.

**Exactement `buckets` entrées, toutes de même poids.** Le palier sert de position dans la liste : une liste d'une autre longueur, ou dont les poids diffèrent, pointe donc discrètement vers la mauvaise texture.

**Un nom de modèle sans `block/` devant.** Un état de bloc ajoute lui-même `block/` : `"model": "mypack:step_stone"` lit donc le fichier à `models/block/step_stone.json`. Écrire `mypack:block/step_stone` cherche `models/block/block/step_stone.json`, qui n'existe pas, et l'entrée est abandonnée sans un mot.

**La même clé que celle que demande le jeu.** Tous les blocs ne sont pas indexés comme leurs propriétés se lisent. La pierre vanilla indexe tout sous `normal`, et non `variant=stone` : une surcharge qui n'écrit que `variant=stone` est fusionnée puis jamais consultée. Écrire les deux clés est sans danger, puisque la fusion se fait clé par clé et qu'un pack l'emporte sur ce qui l'a précédé.

Réglez `worldgenDebug` sur `true` et chaque groupe de dureté est vérifié contre son modèle précompilé à l'entrée dans un monde, en nommant l'état de bloc, le nombre de variantes qui ont survécu, la texture finale de chacune et les packs que le jeu a fusionnés pour en arriver là. C'est le moyen le plus rapide de trouver l'un des trois problèmes ci-dessus, et il avertit aussi quand la surcharge d'un état de bloc partagé a modifié un état que le groupe n'avait jamais nommé.

### Ce qu'il ne touche pas

*groupes de dureté*

Seul le minage propre au joueur est modifié. Les machines qui cassent des blocs lisent directement la dureté du bloc et ne sont pas affectées. Les blocs qu'un joueur place sont tirés comme les autres, puisque le tirage appartient à l'endroit et non au bloc, et un bloc transporté ailleurs prend ce que dit son nouvel endroit.

## Graines d'herbe

*blocs et objets*

`<namespace>/grass_seeds/*.json`

Le chemin du fichier ne sert qu'à le nommer dans le journal, rien d'autre ne le lit : plusieurs fichiers s'empilent donc.

Modifie les graines que peut lâcher la casse d'herbe haute. Un pack ajoute sa propre graine à la liste ou retire une graine vanilla.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Clé            | Type                 | Défaut | Ce qu'elle fait                                                                                                                                                             |
| -------------- | -------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | liste                | aucun  | Graines à ajouter. Chaque entrée est un objet avec les clés ci-dessous.                                                                                                     |
| `add[].item`   | id d'objet           | aucun  | La graine, sous la forme `namespace:name` ou `namespace:name:meta`. Un objet inconnu écrit une ligne dans le journal qui nomme le fichier et l'id, et l'entrée est ignorée. |
| `add[].weight` | nombre               | `10`   | Probabilité de la graine face aux autres de la liste. Les graines de blé vanilla pèsent 10. Jamais moins de 1.                                                              |
| `remove`       | liste d'ids d'objets | aucun  | Graines à retirer de la liste, celles de vanilla comprises. Un `remove` qui ne correspond à aucune entrée écrit dans le journal qu'il n'a rien trouvé.                      |
| `requires`     | liste                | aucun  | Ids de packs qui doivent tous être chargés pour que le fichier s'applique.                                                                                                  |

Les retraits de tous les fichiers s'exécutent d'abord, puis les ajouts de tous les fichiers, de sorte qu'une graine retirée dans un fichier et ajoutée dans un autre reste présente. La liste est remise à celle du jeu avant chaque rechargement, donc retirer un pack rétablit les graines de blé.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-1.md) · [Suivant →](04-crafting-loot-and-trade.md)
