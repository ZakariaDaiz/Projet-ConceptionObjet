package modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une partie pour othello.
 * Contient toutes les methodes et les attributs inhérents à la partie et à son fonctionnement interne.
 */
public class PartieOthello extends Partie {
    // Constantes pour les pions
    private static final int CASE_VIDE = 0;
    private static final int PION_NOIR = 1;
    private static final int PION_BLANC = 2;

    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    private final int taille;

    /**
     * Constructeur qui crée une nouvelle partie avec les paramètres spécifiés.
     *
     * @param taille La taille du plateau (généralement 8)
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir Le joueur noir
     */
    public PartieOthello(int taille, Joueur joueurBlanc, Joueur joueurNoir) {
        super(joueurBlanc, joueurNoir);
        this.taille = taille;
        this.plateau = new int[taille][taille];
        initialiserPlateau();
    }

    /**
     * Prépare le plateau de jeu avec la position de départ.
     */
    @Override
    public void initialiserPlateau() {
        // Initialiser toutes les cases à vide
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                plateau[i][j] = CASE_VIDE;
            }
        }

        // Placer les pions de départ au centre
        int milieu = taille / 2;
        plateau[milieu-1][milieu-1] = PION_BLANC;
        plateau[milieu-1][milieu] = PION_NOIR;
        plateau[milieu][milieu-1] = PION_NOIR;
        plateau[milieu][milieu] = PION_BLANC;

        // Initialiser les scores
        joueurNoir.setScore(2);
        joueurBlanc.setScore(2);
    }

    /**
     * Vérifie si les coordonnées données sont dans les limites du plateau.
     *
     * @param ligne L'indice de ligne
     * @param colonnes L'indice de colonne
     * @return vrai si les coordonnées sont valides, sinon faux
     */
    public boolean coordonnesPossibles(int ligne, int colonnes) {
        return ligne >= 0 && ligne < taille && colonnes >= 0 && colonnes < taille;
    }

    /**
     * Obtient la valeur du pion correspondant à la couleur du joueur.
     *
     * @param joueur Le joueur dont on veut la valeur du pion
     * @return La valeur du pion (1 pour noir, 2 pour blanc)
     */
    private int getValeurPion(Joueur joueur) {
        return (joueur.getCouleur() == 'N') ? PION_NOIR : PION_BLANC;
    }

    /**
     * Vérifie si un coup est valide pour un joueur donné.
     *
     * @param coup Le coup à vérifier
     * @param joueur Le joueur qui joue
     * @return vrai si le coup est valide, sinon faux
     */
    public boolean estValide(Coup coup, Joueur joueur) {
        int couleurJoueur = getValeurPion(joueur);
        int couleurOpposee = (couleurJoueur == PION_NOIR) ? PION_BLANC : PION_NOIR;
        boolean valide = false;

        int ligne = coup.getLigneIndice();
        int colonnes = coup.getColonneIndice();

        if (plateau[ligne][colonnes] != CASE_VIDE) {
            return false;
        }

        for (int[] dir : DIRECTIONS) {
            if (directionValide(ligne, colonnes, dir[0], dir[1], couleurJoueur, couleurOpposee)) {
                valide = true;
                break;
            }
        }

        return valide;
    }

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
    private boolean directionValide(int ligne, int colonne, int dx, int dy, int couleurJoueur, int couleurOpposee) {
        int x = ligne + dx;
        int y = colonne + dy;

        if (!coordonnesPossibles(x, y) || plateau[x][y] != couleurOpposee) {
            return false;
        }

        x += dx;
        y += dy;

        while (coordonnesPossibles(x, y)) {
            if (plateau[x][y] == CASE_VIDE) {
                return false;
            }

            if (plateau[x][y] == couleurJoueur) {
                return true;
            }

            x += dx;
            y += dy;
        }

        return false;
    }

    /**
     * Joue un coup sur le plateau.
     *
     * @param coup Le coup à jouer
     * @return vrai si le coup a été joué, sinon faux
     */
    public boolean jouerCoup(Coup coup) {
        if (coup.passerTour()) {
            verifierFin();
            passerTour();
            return true;
        }

        if (!estValide(coup, joueurCourant)) {
            return false;
        }

        int ligne = coup.getLigneIndice();
        int colonne = coup.getColonneIndice();
        int valeurJoueur = getValeurPion(joueurCourant);
        int valeurAdversaire = (valeurJoueur == PION_NOIR) ? PION_BLANC : PION_NOIR;

        plateau[ligne][colonne] = valeurJoueur;

        int piecesCapture = retournerPions(ligne, colonne, valeurJoueur, valeurAdversaire);

        mettreAJourScores();

        // Passer au joueur suivant
        passerTour();
        verifierFin();
        return true;
    }

    /**
     * Retourne les pions capturés par le coup.
     *
     * @param ligne La ligne du coup
     * @param colonne La colonne du coup
     * @param valeurJoueur La valeur du pion du joueur
     * @param valeurAdversaire La valeur du pion de l'adversaire
     * @return Le nombre de pions retournés
     */
    private int retournerPions(int ligne, int colonne, int valeurJoueur, int valeurAdversaire) {
        int pionsRetournes = 0;

        for (int[] dir : DIRECTIONS) {
            int dx = dir[0];
            int dy = dir[1];
            List<int[]> pionsARetourner = trouverPionsARetourner(ligne, colonne, dx, dy, valeurJoueur, valeurAdversaire);

            for (int[] pos : pionsARetourner) {
                plateau[pos[0]][pos[1]] = valeurJoueur;
                pionsRetournes++;
            }
        }

        return pionsRetournes;
    }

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
    private List<int[]> trouverPionsARetourner(int ligne, int colonne, int dx, int dy, int valeurJoueur, int valeurAdversaire) {
        List<int[]> pionsARetourner = new ArrayList<>();
        int x = ligne + dx;
        int y = colonne + dy;

        while (coordonnesPossibles(x, y) && plateau[x][y] == valeurAdversaire) {
            pionsARetourner.add(new int[]{x, y});
            x += dx;
            y += dy;
        }

        if (!coordonnesPossibles(x, y) || plateau[x][y] != valeurJoueur) {
            pionsARetourner.clear();  // Aucun pion à retourner dans cette direction
        }

        return pionsARetourner;
    }

    /**
     * Met à jour les scores des joueurs en comptant directement les pièces sur le plateau.
     */
    public void mettreAJourScores() {
        joueurNoir.resetScore();
        joueurBlanc.resetScore();

        int scoreNoir = 0;
        int scoreBlanc = 0;

        // Parcourir tout le plateau pour compter les pièces
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (plateau[i][j] == 1) {  // 1 représente les pièces noires
                    scoreNoir++;
                } else if (plateau[i][j] == 2) {  // 2 représente les pièces blanches
                    scoreBlanc++;
                }
            }
        }

        // Mettre à jour les scores des joueurs
        joueurNoir.setScore(scoreNoir);
        joueurBlanc.setScore(scoreBlanc);
    }

    /**
     * Vérifie si le joueur courant peut jouer un coup valide.
     *
     * @return vrai si le joueur peut jouer, sinon faux
     */
    public boolean peutJouer() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                Coup coup = new Coup(i+1, (char)('A' + j));
                if (estValide(coup, joueurCourant)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int[][] getPlateau() {
        return plateau;
    }

    /**
     * Vérifie si la partie est terminée.
     * Une partie est terminée si aucun des joueurs ne peut jouer.
     */
    @Override
    public void verifierFin() {
        if (!peutJouer()) {
            passerTour();

            if (!peutJouer()) {
                partieTermine = true;
            }
        }
    }

    /**
     * Retourne une représentation textuelle de l'état actuel de la partie
     * @return une chaîne de caractères représentant le plateau de jeu
     */
    @Override
    public String toString() {
        String resultat = "";

        resultat += "  ";
        for (int j = 0; j < taille; j++) {
            resultat += " " + (char)('A' + j) + " ";
        }
        resultat += "\n";

        for (int i = 0; i < taille; i++) {
            // Numéro de ligne (1-8)
            resultat += (i + 1) + " ";

            for (int j = 0; j < taille; j++) {
                if (plateau[i][j] == 0) { // Case vide
                    resultat += "\uD83D\uDFE9"; // Carré vert
                } else if (plateau[i][j] == 1) { // Pion noir
                    resultat += "\u26AB"; // Cercle noir
                } else if (plateau[i][j] == 2) { // Pion blanc
                    resultat += "\u26AA"; // Cercle blanc
                }
                resultat += " ";
            }

            resultat += "\n";
        }

        // Ajout des informations de score
        resultat += "\nScore: ";
        resultat += joueurNoir.getNom() + " (Noir): " + joueurNoir.getScore();
        resultat += " | ";
        resultat += joueurBlanc.getNom() + " (Blanc): " + joueurBlanc.getScore();

        return resultat;
    }
}