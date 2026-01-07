# Documentation du Projet de Analyse et Conception

## Vue d'ensemble
Ce projet est un ensemble de jeux de plateau construit selon le modèle MVC (Modèle-Vue-Contrôleur). Il implémente actuellement deux jeux : Othello et Awale. Le projet utilise différents patterns de conception, notamment le pattern Stratégie pour les algorithmes d'IA et le choix des jeux. Cette architecture permet d'ajouter facilement de nouveaux jeux ou stratégies d'IA sans modifier le code existant.

## Organisation des dossiers
- **main**: Classe principale du projet
- **vue**: Contient les éléments d'interface utilisateur
- **controleur**: Contient les contrôleurs qui gèrent la logique du controlleur
- **modele**: Contient les modèles de données et les règles du controlleur. Ce dossier contient les classes obtenues après une étude d'un modèle du domaine

## Classes

### `main.Main`
Classe principale qui lance le controlleur.

```java
package main;

/**
 * Classe principale qui démarre le controlleur avec le controleur.
 */
public class Main extends Ihm {
    /**
     * La méthode qui lance l'application.
     * Crée l'interface utilisateur et initialise le controlleur choisi par l'utilisateur.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args);
}
```

### `vue.Ihm`
Interface qui gère toutes les interactions avec l'utilisateur via la console.

```java
package vue;

/**
 * Gère toutes les iteractions avec l'utilisateur.
 */
public class Ihm {
    /**
     * Constructeur qui initialise un nouveau Scanner pour l'entrée utilisateur.
     */
    public Ihm();
    
    /**
     * Demande à l'utilisateur de choisir le controlleur auquel il souhaite jouer.
     * 
     * @return Le nom du controlleur choisi ("Othello" ou "Awale")
     */
    public String choisirJeu();
    
    /**
     * Demande au joueur de saisir son nom.
     * 
     * @param numJoueur Le numéro du joueur (1 ou 2)
     * @return Le nom saisi par le joueur
     */
    public String saisirNomJoueur(int numJoueur);
    
    /**
     * Affiche un message dans la console.
     * 
     * @param message Le message à afficher
     */
    public void afficherMessage(String message);
    
    /**
     * Demande au joueur de saisir son coup pour Othello.
     * 
     * @param joueur Le nom du joueur qui doit jouer
     * @return Le coup saisi par le joueur sous forme de chaîne
     */
    public String saisirCoup(String joueur);
    
    /**
     * Demande au joueur de saisir son coup pour Awale.
     * 
     * @param joueur Le nom du joueur qui doit jouer
     * @return Le numéro du trou choisi par le joueur
     */
    public int saisirCoupAwale(String joueur);
    
    /**
     * Demande au joueur s'il veut jouer contre l'IA.
     * 
     * @return Le choix du joueur
     */
    public String choixModalite();
    
    /**
     * Demande au joueur de choisir la difficulté de l'IA.
     * 
     * @return Le niveau de difficulté choisi (1 pour aléatoire, 2 pour minimax)
     */
    public int choixDifficulte();
    
    /**
     * Affiche l'état actuel du plateau de controlleur.
     * 
     * @param plateau Une représentation sous forme de chaîne du plateau
     */
    public void afficherPlateau(String plateau);
    
    /**
     * Affiche le coup joué par l'IA.
     * 
     * @param coup Le coup joué par l'IA
     */
    public void afficherCoup(String coup);
    
    /**
     * Affiche le résultat de la partie avec le gagnant et les scores.
     * 
     * @param gagnant Le nom du joueur gagnant (ou vide si ex aequo)
     * @param scoreJ1 Score du premier joueur
     * @param scoreJ2 Score du second joueur
     */
    public void afficherFinDePartie(String gagnant, int scoreJ1, int scoreJ2);
    
    /**
     * Demande aux joueurs s'ils souhaitent rejouer une partie.
     * 
     * @return true si les joueurs veulent rejouer, sinon false
     */
    public boolean demanderRejouer();
}
```

### `controleur.StrategieJeu`
Interface pour le pattern Stratégie appliqué aux différents jeux.

```java
package controleur;

/**
 * Interface pour le pattern Stratégie utilisé pour implémenter différents jeux.
 * Chaque controlleur doit implémenter cette interface.
 */
public interface StrategieJeu {
    /**
     * Initialise une nouvelle partie du controlleur.
     */
    void initialiserPartie();
}
```

### `controleur.Controlleur`
Classe contexte qui utilise l'interface StrategieJeu selon le pattern Stratégie.

```java
package controleur;

/**
 * Classe Contexte qui utilise l'interface StrategieJeu selon le design Pattern Strategie.
 * Permet de generaliser le projet, en ajoutant autant des differents jeux qu'on veut.
 */
public class Jeu {
    /**
     * Constructeur qui initialise le controlleur avec la stratégie choisie.
     * 
     * @param j La stratégie de controlleur à utiliser
     */
    public Jeu(StrategieJeu j);
    
    /**
     * Initialise une nouvelle partie du controlleur choisi.
     */
    public void initialiserPartie();
}
```

### `controleur.OthelloControleur`
Cette classe gère le déroulement du controlleur Othello. Elle communique avec les objets du modèle pour la gestion de chaque partie.

```java
package controleur;

/**
 * Gère le démarrage, le déroulement et la fin d'une partie d'Othello.
 * Implémente l'interface StrategieJeu.
 */
public class OthelloControleur implements StrategieJeu {
    /**
     * Taille du plateau de controlleur (constante publique).
     */
    public static final int taille = 4;
    
    /**
     * Constructeur du contrôleur.
     * 
     * @param vue L'interface utilisateur à utiliser
     */
    public OthelloControleur(Ihm vue);
    
    /**
     * Initialise une nouvelle partie.
     * La taille est dynamique et peut être changée avec la variable taille.
     * Lance la partie.
     */
    @Override
    public void initialiserPartie();
    
    /**
     * Initialise les joueurs de la partie selon le mode de controlleur choisi.
     * 
     * @param joueurNoir Le joueur noir déjà créé
     */
    private void initialiserJoueurs(Joueur joueurNoir);
    
    /**
     * Gère le déroulement de la partie tour par tour.
     */
    public void jouerPartie();
    
    /**
     * Gère le tour de controlleur d'un joueur humain.
     * 
     * @param joueurActuel Le joueur humain
     */
    private void jouerCoupHumain(Joueur joueurActuel);
    
    /**
     * Traite la demande de passer son tour.
     * 
     * @return true si le coup est valide, false sinon
     */
    private boolean traiterCoupPasser();
    
    /**
     * Traite un coup normal (non "passer").
     * 
     * @param saisie La saisie du joueur
     * @return true si le coup est valide, false sinon
     */
    private boolean traiterCoupNormal(String saisie);
    
    /**
     * Vérifie si le format de la saisie est valide.
     * 
     * @param saisie La saisie à vérifier
     * @return true si le format est valide, false sinon
     */
    private boolean estFormatValide(String saisie);
    
    /**
     * Crée un objet Coup à partir de la saisie.
     * 
     * @param saisie La saisie du joueur
     * @return Un objet Coup si la saisie est valide, null sinon
     */
    private Coup creerCoup(String saisie);
    
    /**
     * Affiche le résultat de la partie et propose de rejouer.
     */
    public void afficherResultat();
    
    /**
     * Propose une nouvelle partie et la prépare si le joueur accepte.
     * 
     * @return true si le joueur veut rejouer, false sinon
     */
    public boolean proposerNouvellePartie();
    
    /**
     * Affiche les statistiques finales de la partie.
     */
    public void afficherStatistiquesFinales();
}
```

### `controleur.AwaleControlleur`
Cette classe gère le déroulement du controlleur Awale. Elle communique avec les objets du modèle pour la gestion de chaque partie.

```java
package controleur;

/**
 * Gère le démarrage, le déroulement et la fin d'une partie d'Awale.
 * Implémente l'interface StrategieJeu.
 */
public class AwaleControlleur implements StrategieJeu {
    /**
     * Constructeur du contrôleur.
     * 
     * @param vue L'interface utilisateur à utiliser
     */
    public AwaleControlleur(Ihm vue);
    
    /**
     * Initialise une nouvelle partie d'Awale.
     * Lance la partie.
     */
    @Override
    public void initialiserPartie();
    
    /**
     * Initialise les joueurs de la partie.
     */
    private void initialiserJoueurs();
    
    /**
     * Gère le déroulement de la partie tour par tour.
     */
    public void jouerPartie();
    
    /**
     * Gère le tour de controlleur d'un joueur.
     * 
     * @param joueurCourant Le joueur dont c'est le tour
     */
    public void jouerCoup(Joueur joueurCourant);
    
    /**
     * Affiche le résultat de la partie et propose de rejouer.
     */
    public void afficherResultat();
    
    /**
     * Propose une nouvelle partie et la prépare si le joueur accepte.
     * 
     * @return true si le joueur veut rejouer, false sinon
     */
    public boolean proposerNouvellePartie();
    
    /**
     * Affiche les statistiques finales de la partie.
     */
    public void afficherStatistiquesFinales();
}
```

### `modele.Coup`
Représente un coup joué par un joueur dans le controlleur Othello.

```java
package modele;

/**
 * Représente un coup joué par un joueur dans Othello.
 * Un coup est défini par une ligne (1-8) et une colonne (A-H).
 */
public class Coup {
    /**
     * Constructeur pour un coup normal.
     * 
     * @param ligne Le numéro de ligne (1-8)
     * @param colonne La lettre de colonne (A-H)
     */
    public Coup(int ligne, char colonne);
    
    /**
     * Constructeur pour passer son tour.
     * 
     * @param pass Le caractère 'P' pour indiquer qu'on passe son tour
     */
    public Coup(char pass);
    
    /**
     * Vérifie si c'est un passage de tour.
     * 
     * @return vrai si le joueur passe son tour, sinon faux
     */
    public boolean passerTour();
    
    /**
     * Obtient l'indice de colonne (commence à 0).
     * 
     * @return L'indice de colonne (0-7 pour A-H)
     */
    public int getColonneIndice();
    
    /**
     * Obtient l'indice de ligne (commence à 0).
     * 
     * @return L'indice de ligne (0-7 pour les lignes 1-8)
     */
    public int getLigneIndice();
    
    /**
     * Renvoie une représentation en texte du coup.
     * 
     * @return Représentation en texte du coup
     */
    @Override
    public String toString();
}
```

### `modele.Joueur`
Représente un joueur dans le controlleur.

```java
package modele;

/**
 * Représente un joueur.
 * Stocke les informations du joueur et permet de les récupérer.
 */
public class Joueur {
    /**
     * Constructeur qui crée un joueur avec un nom et une couleur.
     * 
     * @param nom Le nom du joueur
     * @param couleur La couleur du joueur ('N' pour noir, 'B' pour blanc)
     */
    public Joueur(String nom, char couleur);
    
    /**
     * Constructeur qui crée un joueur avec un nom, une couleur et un niveau de difficulté.
     * Utilisé pour créer un joueur IA.
     * 
     * @param nom Le nom du joueur
     * @param couleur La couleur du joueur
     * @param difficulte Le niveau de difficulté de l'IA
     */
    public Joueur(String nom, char couleur, int difficulte);
    
    /**
     * Obtient le nom du joueur.
     * 
     * @return Le nom du joueur
     */
    public String getNom();
    
    /**
     * Obtient la couleur du joueur.
     * 
     * @return La couleur du joueur ('N' pour noir, 'B' pour blanc)
     */
    public char getCouleur();
    
    /**
     * Obtient le niveau de difficulté de l'IA.
     * 
     * @return Le niveau de difficulté
     */
    public int getModalite();
    
    /**
     * Obtient le score actuel du joueur.
     * 
     * @return Le score du joueur
     */
    public int getScore();
    
    /**
     * Remet le score du joueur à 0.
     */
    public void resetScore();
    
    /**
     * Définit le score du joueur.
     * 
     * @param score Le score à ajouter
     */
    public void setScore(int score);
    
    /**
     * Incrémente le nombre de parties gagnées par le joueur.
     */
    public void setNbPartiesGagnes();
    
    /**
     * Renvoie une représentation en texte du joueur.
     * 
     * @return Représentation en texte du joueur
     */
    @Override
    public String toString();
}
```

### `modele.Partie`
Classe abstraite qui représente une partie de controlleur, servant de base pour les différents jeux.

```java
package modele;

/**
 * Classe abstraite représentant une partie de controlleur.
 * Contient les attributs et méthodes communs à tous les jeux.
 */
public abstract class Partie {
    /**
     * Constructeur qui initialise les joueurs et le plateau.
     *
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir Le joueur noir
     */
    public Partie(Joueur joueurBlanc, Joueur joueurNoir);
    
    /**
     * Initialise le plateau de controlleur selon les règles spécifiques du controlleur.
     */
    public abstract void initialiserPlateau();
    
    /**
     * Obtient le joueur noir.
     *
     * @return Le joueur noir
     */
    public Joueur getJoueurNoir();
    
    /**
     * Obtient le joueur blanc.
     *
     * @return Le joueur blanc
     */
    public Joueur getJoueurBlanc();
    
    /**
     * Obtient le joueur courant.
     *
     * @return Le joueur courant
     */
    public Joueur getJoueurCourant();
    
    /**
     * Définit le joueur courant.
     *
     * @param joueurCourant Le nouveau joueur courant
     */
    public void setJoueurCourant(Joueur joueurCourant);
    
    /**
     * Vérifie si la partie est terminée.
     *
     * @return vrai si la partie est terminée, sinon faux
     */
    public boolean estTerminee();
    
    /**
     * Définit si la partie est terminée.
     *
     * @param termine vrai si la partie est terminée, sinon faux
     */
    public void setTermine(boolean termine);
    
    /**
     * Passe le tour au joueur suivant.
     */
    public void passerTour();
    
    /**
     * Détermine le joueur gagnant de la partie.
     *
     * @return Le joueur gagnant, ou null en cas d'égalité ou si la partie n'est pas terminée
     */
    public Joueur joueurGagnant();
    
    /**
     * Obtient le score d'un joueur.
     *
     * @param joueur Le joueur dont on veut le score
     * @return Le score du joueur
     */
    public int getScore(Joueur joueur);
    
    /**
     * Vérifie si la partie est terminée.
     * Cette méthode doit être implémentée par les sous-classes pour vérifier
     * les conditions de fin de partie spécifiques à chaque controlleur.
     */
    public abstract void verifierFin();
    
    /**
     * Retourne une représentation textuelle de l'état actuel de la partie.
     *
     * @return une chaîne de caractères représentant le plateau de controlleur
     */
    @Override
    public abstract String toString();
}
```

### `modele.PartieOthello`
Représente une partie d'Othello. Étend la classe Partie.

```java
package modele;

/**
 * Représente une partie pour Othello.
 * Contient toutes les méthodes et les attributs inhérents à la partie et à son fonctionnement interne.
 */
public class PartieOthello extends Partie {
    /**
     * Constructeur qui crée une nouvelle partie avec les paramètres spécifiés.
     * 
     * @param taille La taille du plateau (généralement 8)
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir Le joueur noir
     */
    public PartieOthello(int taille, Joueur joueurBlanc, Joueur joueurNoir);
    
    /**
     * Prépare le plateau de controlleur avec la position de départ.
     */
    @Override
    public void initialiserPlateau();
    
    /**
     * Vérifie si les coordonnées données sont dans les limites du plateau.
     * 
     * @param ligne L'indice de ligne
     * @param colonnes L'indice de colonne
     * @return vrai si les coordonnées sont valides, sinon faux
     */
    public boolean coordonnesPossibles(int ligne, int colonnes);
    
    /**
     * Obtient la valeur du pion correspondant à la couleur du joueur.
     *
     * @param joueur Le joueur dont on veut la valeur du pion
     * @return La valeur du pion (1 pour noir, 2 pour blanc)
     */
    private int getValeurPion(Joueur joueur);
    
    /**
     * Vérifie si un coup est valide pour un joueur donné.
     * 
     * @param coup Le coup à vérifier
     * @param joueur Le joueur qui joue
     * @return vrai si le coup est valide, sinon faux
     */
    public boolean estValide(Coup coup, Joueur joueur);
    
    /**
     * Vérifie si une direction donnée est valide pour un coup.
     *
     * @param ligne La ligne du coup
     * @param colonne La colonne du coup
     * @param dx Le déplacement en x (ligne)
     * @param dy Le déplacement en y (colonne)
     * @param couleurJoueur La couleur du joueur actuel
     * @param couleurOpposee La couleur du joueur adverse
     * @return vrai si la direction est valide, sinon faux
     */
    private boolean directionValide(int ligne, int colonne, int dx, int dy, int couleurJoueur, int couleurOpposee);
    
    /**
     * Joue un coup sur le plateau.
     * 
     * @param coup Le coup à jouer
     * @return vrai si le coup a été joué, sinon faux
     */
    public boolean jouerCoup(Coup coup);
    
    /**
     * Retourne les pions capturés par le coup.
     *
     * @param ligne La ligne du coup
     * @param colonne La colonne du coup
     * @param valeurJoueur La valeur du pion du joueur
     * @param valeurAdversaire La valeur du pion de l'adversaire
     * @return Le nombre de pions retournés
     */
    private int retournerPions(int ligne, int colonne, int valeurJoueur, int valeurAdversaire);
    
    /**
     * Trouve les pions à retourner dans une direction donnée.
     *
     * @param ligne La ligne du coup
     * @param colonne La colonne du coup
     * @param dx Le déplacement en x (ligne)
     * @param dy Le déplacement en y (colonne)
     * @param valeurJoueur La valeur du pion du joueur
     * @param valeurAdversaire La valeur du pion de l'adversaire
     * @return La liste des positions des pions à retourner
     */
    private List<int[]> trouverPionsARetourner(int ligne, int colonne, int dx, int dy, int valeurJoueur, int valeurAdversaire);
    
    /**
     * Met à jour les scores des joueurs en comptant les pièces sur le plateau.
     */
    public void mettreAJourScores();
    
    /**
     * Vérifie si le joueur courant peut jouer un coup valide.
     * 
     * @return vrai si le joueur peut jouer, sinon faux
     */
    public boolean peutJouer();
    
    /**
     * Retourne le plateau de controlleur.
     * 
     * @return Le plateau de controlleur comme tableau 2D
     */
    public int[][] getPlateau();
    
    /**
     * Vérifie si la partie est terminée.
     * Une partie est terminée si aucun des joueurs ne peut jouer.
     */
    @Override
    public void verifierFin();
    
    /**
     * Retourne une représentation textuelle de l'état actuel de la partie.
     * 
     * @return Une chaîne représentant le plateau de controlleur
     */
    @Override
    public String toString();
}
```

### `modele.PartieAwale`
Représente une partie d'Awale. Étend la classe Partie.

```java
package modele;

/**
 * Représente une partie pour Awale.
 * Contient toutes les méthodes et les attributs inhérents à la partie et à son fonctionnement interne.
 */
public class PartieAwale extends Partie {
    /**
     * Constructeur qui crée une nouvelle partie avec les paramètres spécifiés.
     *
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir Le joueur noir
     */
    public PartieAwale(Joueur joueurBlanc, Joueur joueurNoir);
    
    /**
     * Prépare le plateau de controlleur avec la position de départ.
     */
    @Override
    public void initialiserPlateau();
    
    /**
     * Contrôle si un coup est valide dans le controlleur Awale.
     *
     * @param joueur Le joueur qui joue
     * @param coup Le numéro du trou choisi
     * @return vrai si le coup est valide, sinon faux
     */
    public boolean controleCoup(Joueur joueur, int coup);
    
    /**
     * Joue un coup sur le plateau d'Awale.
     *
     * @param joueur Le joueur qui joue
     * @param coup Le numéro du trou choisi
     * @param plateau Le plateau de controlleur
     */
    public void jouer(Joueur joueur, int coup, int[][] plateau);
    
    /**
     * Teste si un coup crée une situation de famine.
     *
     * @param joueur Le joueur qui joue
     * @param coup Le numéro du trou choisi
     * @return vrai si le coup crée une famine, sinon faux
     */
    public boolean testFamine(Joueur joueur, int coup);
    
    /**
     * Met à jour les scores des joueurs après une capture de graines.
     *
     * @param joueur Le joueur qui a joué
     * @param grainesCapture Le nombre de graines capturées
     */
    public void mettreAJourScores(Joueur joueur, int grainesCapture);
    
    /**
     * Vérifie si la partie est terminée.
     * Une partie est terminée si un joueur n'a plus de graines.
     */
    @Override
    public void verifierFin();
    
    /**
     * Retourne une représentation textuelle de l'état actuel de la partie.
     * 
     * @return Une chaîne représentant le plateau de controlleur
     */
    @Override
    public String toString();
}
```

### `modele.IA`
Classe Contexte qui utilise l'interface Strategie selon le design Pattern Strategie.

```java
package modele;

/**
 * Classe Contexte qui utilise l'interface Strategie selon le design Pattern Strategie.
 * Gère le comportement d'une IA dans le controlleur Othello.
 */
public class IA {
    /**
     * Constructeur de la classe IA.
     *
     * @param joueur l'IA
     * @param strategie la strategie que l'ia doit utiliser pour choisir son coup
     */
    public IA(Joueur joueur, Strategie strategie);

    /**
     * Choisit le coup que l'IA va jouer selon la stratégie.
     *
     * @param partieOthello Etat de la partie
     * @param joueurActuel Joueur Actuel
     * @return Le coup choisi par la stratégie
     */
    public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel);

    /**
     * Obtient le joueur associé à l'IA.
     *
     * @return Le joueur
     */
    public Joueur getJoueur();
}
```

### `modele.Strategie`
Interface définissant le comportement d'une stratégie pour l'IA.

```java
package modele;

/**
 * Interface définissant le comportement d'une stratégie pour l'IA.
 * Pattern Stratégie pour permettre différents algorithmes de choix de coup.
 */
public interface Strategie {
    /**
     * Détermine le meilleur coup à jouer selon la stratégie.
     *
     * @param partieOthello L'état actuel de la partie
     * @param joueur Joueur actuel
     * @return Le coup choisi par l'IA
     */
    Coup choisirCoup(PartieOthello partieOthello, Joueur joueur);
}
```

### `modele.StrategieAleatoire`
Implémentation de l'interface Strategie qui choisit aléatoirement un coup parmi les coups valides.

```java
package modele;

/**
 * Stratégie qui choisit aléatoirement un coup parmi les coups valides.
 * Implémentation simple de l'interface Strategie.
 */
public class StrategieAleatoire implements Strategie {
    /**
     * Détermine le coup à jouer pour l'IA.
     *
     * @param partieOthello L'état actuel de la partie
     * @param joueurActuel Le joueur IA
     * @return Le coup choisi par l'IA
     */
    @Override
    public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel);

    /**
     * Trouve tous les coups possibles pour un joueur.
     *
     * @param joueur Le joueur pour lequel on cherche les coups
     * @param partieOthello L'état actuel de la partie
     * @return Un ensemble des coups possibles
     */
    private Set<Coup> trouverCoupsPossibles(Joueur joueur, PartieOthello partieOthello);

    /**
     * Sélectionne aléatoirement un coup parmi les coups possibles.
     *
     * @param coups Set contenant tous les coups que l'IA peut jouer
     * @return Un coup aléatoire
     */
    private Coup selectionnerCoupAleatoire(Set<Coup> coups);
}
```

### `modele.StrategieMiniMax`
Implémentation de l'interface Strategie qui utilise l'algorithme Minimax pour choisir le meilleur coup.

```java
package modele;

/**
 * Stratégie qui utilise l'algorithme Minimax pour choisir le meilleur coup.
 * Implémentation avancée de l'interface Strategie.
 */
public class StrategieMiniMax implements Strategie {
    /**
     * Détermine le coup à jouer pour l'IA.
     * Utilise l'algorithme Minimax pour trouver le meilleur coup.
     *
     * @param partieOthello L'état actuel de la partie
     * @param joueurActuel Le joueur IA
     * @return Le coup choisi par l'IA
     */
    @Override
    public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel);

    /**
     * Algorithme de MiniMax qui détermine le meilleur coup à jouer.
     * Évalue récursivement les états de controlleur possibles jusqu'à une certaine profondeur.
     *
     * @param partieOthello État de la partie sur laquelle l'algorithme applique le coup
     * @param profondeur Profondeur utilisée pour arrêter la recherche
     * @param estMax True = tour de l'IA, False = tour du joueur
     * @return Le score de l'état de controlleur évalué
     */
    public int minimax(PartieOthello partieOthello, int profondeur, Boolean estMax);

    /**
     * Fonction d'évaluation utilisée pour déterminer la valeur d'un état de controlleur.
     * Prend en compte la position des pièces sur le plateau.
     *
     * @param partieOthello État de la partie
     * @return Score d'évaluation
     */
    public int evaluation(PartieOthello partieOthello);

    /**
     * Trouve tous les coups possibles pour un joueur.
     *
     * @param joueur Le joueur pour lequel on cherche les coups
     * @param partieOthello L'état actuel de la partie
     * @return Un ensemble des coups possibles
     */
    private Set<Coup> trouverCoupsPossibles(Joueur joueur, PartieOthello partieOthello);

    /**
     * Copie la partie pour créer des états sur lesquels l'algorithme peut tester des coups.
     * Permet de simuler des coups sans modifier la partie originale.
     *
     * @param partieOthello Partie à copier
     * @return Une nouvelle instance de partie
     */
    public PartieOthello copierPartie(PartieOthello partieOthello);
}
```

## Explication des patterns de conception utilisés

### Pattern MVC (Modèle-Vue-Contrôleur)
Le projet est structuré selon le pattern MVC qui sépare les responsabilités :
- **Modèle** : Le modele contient les donnèes, les etats et la logique applicative
- **Vue** : La vue fournit une prèsentation du modèle. Elle gere tous les interactions avec l'utilisateur
- **Contrôleur** : Le controleur recoit les entrèes des utilisateurs et les interprete et manipule le modele en consequence 


### Le projet utilise le pattern Stratégie à deux niveaux comme prevu dans le modele MVC:

1. **Stratégies d'IA** :
   - Interface `Strategie` définit le comportement commun
   - Implémentations concrètes : `StrategieAleatoire` et `StrategieMiniMax`
   - Classe contexte : `IA` qui utilise une stratégie spécifique

2. **Stratégies de Jeu** :
   - Interface `StrategieJeu` définit le comportement commun à tous les jeux
   - Implémentations concrètes : `OthelloControleur` et `AwaleControlleur`
   - Classe contexte : `Jeu` qui utilise une stratégie de controlleur spécifique

### Classe abstraite 
La classe abstraite `Partie` est implimente pour gerer les differents type de partie :
- Contiens les methodes qui sont communs à tous les partie 
- Délègue certaines étapes aux sous-classes `PartieOthello` et `PartieAwale`

### Pattern Composite
La vue est un composite constituè d'element d'IHM.