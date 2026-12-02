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