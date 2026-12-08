# 💭 Réflexions

Réponses aux questions de réflexion posées à la fin de chaque exercice.

---

## POO · Héros (interfaces)

**1. Votre `Team` range un guerrier, un mage et un archer dans une seule `List<Hero>`.**  
**Pourquoi Java l'accepte-t-il ?**  
Le `Warrior`, le `Mage` et l'`Archer` sont tous les 3 des `Hero` car chacun d'eux 
implémente l'interface `Hero`.  
`List<Hero>` accepte tout objet qui est un `Hero`, elle accepte donc les 3.

**2. Dans `totalDamage()`, comment Java sait-il quelle méthode `attack()` appeler ?**  
`Hero` est une **interface**. Elle impose 2 méthodes : `getName()` et `attack()`.  
Chacune des classes qui implémente `Hero` doit écrire le code des méthodes imposées.  
Dans `totalDamage()`, la variable de la boucle est de type `Hero`, mais chaque objet 
garde son vrai type (`Warrior`, `Mage` ou `Archer`) => à l'exécution, 
Java appelle la version de `attack()` écrite dans cette classe.  
C'est le **polymorphisme** : un même appel de méthode, un comportement différent 
selon l'objet.

**3. `getName()` s'écrit de la même façon dans chaque héros, `attack()` jamais deux 
fois pareil.**  
**L'interface vous a-t-elle évité de recopier du code ? Qu'en concluez-vous ?**  
Non : j'ai écrit `name` et `getName()` trois fois, à l'identique.  
L'interface n'évite pas de recopier du code car **elle ne contient aucun code**.  
Elle déclare seulement **ce que** chaque classe doit savoir faire (pas **comment**).  
Elle permet de traiter des objets différents de la même façon.  
*Pour partager le code commun, il faudrait une **classe mère abstraite** 
(`extends` au lieu de `implements`).*

---

## POO · Playlist (objet comme attribut)

### Étape 1 : la playlist

**1. `Song` a un attribut `artist` de type `Artist`, et non un `String`.**  
**Pour afficher le nom de l'artiste d'une chanson, qu'avez-vous écrit ? Pourquoi faut-il deux appels ?**  
J'ai écrit `song.getArtist().getName()`.  
Le premier appel, `getArtist()`, renvoie l'**objet** `Artist` de la chanson, et non son nom.  
Le second appel, `getName()`, renvoie le nom de cet objet `Artist`.  
Il faut deux appels parce que la chanson ne connaît pas le nom de l'artiste : elle connaît
seulement l'objet `Artist`, et c'est lui qui connaît son nom.

**2. Votre playlist contient trois `Song`, et deux d'entre elles sont de Queen.**  
**Combien d'objets `Artist` existent dans votre programme ? Combien d'objets `Song` ?**  
Il existe **2** objets `Artist` (Queen et Stromae) et **3** objets `Song`.  
Chaque `new` crée un objet : j'ai écrit 2 fois `new Artist(...)` et 3 fois `new Song(...)`.

### Étape 2 : l'artiste change de nom

**1. Vous n'avez renommé qu'un seul objet `Artist`.**  
**Que deviennent les deux titres de Queen dans la playlist ? Pourquoi ?**  
Les deux titres affichent le nouveau nom, « Queen + Adam Lambert ».  
Les deux chansons ne gardent pas une copie du nom : elles contiennent **le même objet** `queen`.  
Quand je renomme cet objet, toutes les chansons qui le contiennent affichent le nouveau nom,
car `getInformation()` demande le nom à l'artiste **au moment de l'affichage**.

**2. `queen` et `otherQueen` portent le même nom.**  
**`songsBy` trouve-t-il le même nombre de titres pour les deux ? Pourquoi ?**  
Non : `songsBy(queen)` trouve 2 titres, et `songsBy(otherQueen)` n'en trouve aucun.  
Dans `songsBy`, je compare les artistes avec `==`. Avec des objets, `==` ne compare pas
leur contenu : il vérifie s'il s'agit du **même objet**, créé par le même `new`.  
`otherQueen` a été créé par un autre `new` : c'est un second objet, distinct, même si son nom
est identique. Aucune chanson ne le contient.

### Étape 3 : protéger la playlist

**1. Que devient la playlist après `clear()`, avant votre correction ?**  
**Comment l'avez-vous empêché, et pourquoi ça marche ?**  
Avant la correction, la playlist est **vidée** : elle passe de 3 chansons à 0.  
`getSongs()` renvoyait `songs`, c'est-à-dire **la vraie liste** de la playlist, et non une copie.
Le `Main` avait donc un accès direct à cette liste, et `clear()` la vidait.  
Le `private` protège l'**attribut**, mais pas l'**objet** qu'on laisse sortir par un getter.

Pour l'empêcher, `getSongs()` renvoie maintenant `List.copyOf(songs)` : une **copie non modifiable**
de la liste.  
Le `Main` peut lire les chansons, mais pas modifier la liste : `clear()` est refusé avec une
`UnsupportedOperationException`.  
Et même si on pouvait modifier la copie, la vraie liste de la playlist n'en serait pas affectée :
la playlist garde ses 3 chansons.  
*C'est le principe de l'**encapsulation** : la classe contrôle elle-même ce qu'on peut faire de ses données.*