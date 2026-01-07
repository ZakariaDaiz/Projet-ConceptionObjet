package modele;

import vue.Ihm;

/**
 * Représente un coup joué par un joueur.
 * Un coup est défini par une ligne (1-8) et une colonne (A-H).
 */
public class Coup {

    private int ligne;
    private char colonne;
    private boolean passerTour;

    /**
     * Constructeur pour un coup .
     *
     * @param ligne Le numéro de ligne (1-8)
     * @param colonne La lettre de colonne (A-H)
     */

    public Coup(int ligne, char colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.passerTour = false;
    }

    /**
     * Constructeur pour passer son tour.
     *
     * @param pass Le caractère 'P' pour indiquer qu'on passe son tour
     */

    public Coup(char pass) {
        if (pass == 'P') {
            this.passerTour = true;
        }
    }

    public boolean passerTour() {
        return passerTour;
    }


    /**
     * Obtient l'indice de colonne (commence à 0).
     *
     * @return L'indice de colonne (0-7 pour A-H)
     */

    public int getColonneIndice() {
        return Character.toUpperCase(colonne) - 'A';
    }

    /**
     * Obtient l'indice de ligne (commence à 0).
     *
     * @return L'indice de ligne (0-7 pour les lignes 1-8)
     */

    public int getLigneIndice() {
        return ligne - 1;
    }

    // Dans la classe Coup
    public static boolean estFormatValide(String saisie, int taille) {
        if (saisie.length() != 2) {
            return false;
        }

        char premiereLettre = saisie.charAt(0);
        char deuxiemeLettre = saisie.charAt(1);

        return Character.isDigit(premiereLettre) &&
                Character.isLetter(deuxiemeLettre) &&
                premiereLettre >= '1' &&
                premiereLettre <= ('0' + taille) &&
                deuxiemeLettre >= 'A' &&
                deuxiemeLettre <= ('A' + taille - 1);
    }

    public static Coup creerCoup(String saisie, int taille) {
        if (!estFormatValide(saisie, taille)) {
            return null;
        }

        int ligne = Character.getNumericValue(saisie.charAt(0));
        char colonne = saisie.charAt(1);
        return new Coup(ligne, colonne);
    }


    @Override
    public String toString() {
        if (passerTour) {
            return "Passer tour";
        }
        return ligne + " " + colonne;
    }
}