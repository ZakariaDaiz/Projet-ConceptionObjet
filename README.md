# Projet : Collection de Jeux de Plateau (Othello & Awale)

Ce projet est une application Java implémentant deux jeux de plateau classiques : **Othello** et **Awale**. Ce travail a été réalisé dans un cadre **universitaire**, où l'objectif principal était de mettre l'accent sur la partie **modélisation** et l'application de concepts de conception logicielle avancés.

## 🎯 Objectifs du Projet
La priorité de ce projet a été de concevoir une architecture robuste et évolutive en utilisant le modèle **MVC (Modèle-Vue-Contrôleur)**. L'accent mis sur la modélisation a permis de séparer strictement la logique métier des règles de jeu, l'interface utilisateur et la gestion du flux de contrôle.

## 🏗️ Architecture et Design Patterns
Grâce à une modélisation rigoureuse, le projet intègre plusieurs patrons de conception (*design patterns*) :

* **Pattern Stratégie (IA)** : Utilisé pour définir différents comportements d'intelligence artificielle (Aléatoire ou Minimax) sans modifier le code des joueurs.
* **Pattern Stratégie (Jeux)** : Appliqué aux contrôleurs pour permettre de basculer facilement entre les règles de l'Othello et de l'Awale via une interface commune `StrategieJeu`.
* **Classe Abstraite & Héritage** : Utilisation d'une classe parente `Partie` pour factoriser les attributs et méthodes communs (plateau, joueurs, scores), spécialisée ensuite par `PartieOthello` et `PartieAwale`.
* **Pattern Composite** : La vue est structurée comme un composite d'éléments d'interface utilisateur (IHM).

## 🎮 Fonctionnalités
* **Multi-jeux** : Choix entre Othello et Awale au lancement.
* **Intelligence Artificielle (Othello)** :
    * **Naïf (Aléatoire)** : L'IA choisit un coup valide au hasard.
    * **Avancé (Minimax)** : L'IA analyse les états futurs du plateau pour maximiser ses chances de victoire.
* **Mode Multijoueur** : Deux joueurs humains peuvent s'affronter en local.
* **Gestion des Scores** : Mise à jour automatique des points et affichage des statistiques finales.

## 📂 Organisation des Dossiers
* `src/main` : Point d'entrée de l'application (`Main.java`).
* `src/vue` : Gestion de toutes les interactions avec l'utilisateur via la console (`Ihm.java`).
* `src/controleur` : Logique de contrôle gérant le déroulement des parties.
* `src/modele` : Cœur du système contenant les données, les règles métier et les algorithmes d'IA.

## 🚀 Installation et Exécution
1.  Assurez-vous de disposer du **JDK 8** ou supérieur.
2.  Compilez les fichiers sources ou importez le projet dans un IDE (comme IntelliJ IDEA via le fichier `.iml` fourni).
3.  Lancez la classe `main.Main`.
4.  Suivez les instructions dans la console pour choisir votre jeu, configurer les joueurs et commencer à jouer.