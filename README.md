# ☕ Java Fondamentaux

Exercices Java sur la programmation orientée objet, les tests unitaires et l'API Stream.

## 📝 Description
*Exercices réalisés dans le cadre de la formation Concepteur Développeur d'Applications à Ada Tech School (spécialisation full-stack).*

Ce dépôt suit mon apprentissage de Java. Chaque exercice est rangé dans le package de son thème et fait pratiquer une notion précise.

## 📚 Exercices

| Thème | Exercice | Notions pratiquées |
|-------|----------|--------------------|
| POO | Héros | Interface, `implements`, `@Override`, `List<Hero>`, polymorphisme |
| POO | Playlist | Objet comme attribut, référence partagée, encapsulation, exceptions |

Mes réponses aux questions de réflexion de chaque exercice sont dans [REFLEXION.md](REFLEXION.md).

## 🛠️ Technologies et outils
- Java 25
- Maven
- JUnit 5
- IntelliJ IDEA

## 📂 Structure du projet

```
java-fondamentaux/
├── src/main/java/com/ada/spedev/lucille/
│   └── poo/
│       ├── heroes/      ← interface Hero, Warrior, Mage, Archer, Team
│       └── playlist/    ← Artist, Song, Playlist, Album
├── src/test/java/com/ada/spedev/lucille/
├── pom.xml
├── README.md
└── REFLEXION.md
```

## 🚀 Lancer un exercice

**Prérequis :** JDK 25 ou plus récent.

**Avec IntelliJ IDEA**
1. Cloner le dépôt : `git clone https://github.com/Lucille-R/java-fondamentaux.git`
2. Ouvrir le dossier `java-fondamentaux` dans IntelliJ (le projet Maven est détecté automatiquement).
3. Ouvrir le `Main` d'un exercice et lancer sa méthode `main`.

**En ligne de commande** (Maven installé)
```bash
mvn compile
java -cp target/classes com.ada.spedev.lucille.poo.heroes.Main
java -cp target/classes com.ada.spedev.lucille.poo.playlist.Main
```

## 👤 Auteure
**Lucille Richard** · [LinkedIn](https://www.linkedin.com/in/lucille-richard) · Étudiante chez Ada Tech School

## 🎓 Contexte

Projet réalisé dans un cadre pédagogique · Ada Tech School