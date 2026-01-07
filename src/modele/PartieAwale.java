package modele;

import controleur.OthelloControleur;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une partie pour Awale.
 * Contient toutes les methodes et les attributs inhérents à la partie et à son fonctionnement interne.
 */
public class PartieAwale extends Partie {

    /**
     * Constructeur qui crée une nouvelle partie avec les paramètres spécifiés.
     *
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir  Le joueur noir
     */
    public PartieAwale(Joueur joueurBlanc, Joueur joueurNoir) {
        super(joueurBlanc, joueurNoir);
        this.plateau = new int[2][6];
        initialiserPlateau();
    }

    /**
     * Prépare le plateau de jeu avec la position de départ.
     */
    @Override
    public void initialiserPlateau() {
        // Initialiser toutes les cases à vide
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 6; j++) {
                plateau[i][j] = 4;
            }
        }


        // Initialiser les scores
        joueurNoir.setScore(0);
        joueurBlanc.setScore(0);
    }

    public boolean controleCoup(Joueur joueur, int coup) {
        if (coup < 1 || coup > 6) {
            return false;
        }
        if (joueur == joueurBlanc) {
            if (plateau[0][coup-1] == 0 || testFamine(joueur, coup)) {
                return false;
            }
        } else {
            if (plateau[1][coup-1] == 0 || testFamine(joueur, coup)) {
                return false;
            }
        }
        return true;
    }

    public void jouer(Joueur joueur, int coup, int[][] plateau) {
        int y; // ligne
        boolean sens; // sens pour mettres les graines
        if (joueur == joueurNoir) {
            y = 1;
            sens = true;
        } else {
            y = 0;
            sens = false;
        }

        int nbGraines = plateau[y][coup-1];
        plateau[y][coup-1] = 0;

        int ligne = y;
        int colonne = coup-1;

        for (int i = 0; i < nbGraines; i++) {
            if (sens) {
                colonne++;
                if (colonne > 5) {
                    sens = false;
                    ligne = 0;
                    colonne = 5;
                }
            } else {
                colonne--;
                if (colonne < 0) {
                    sens = true;
                    ligne = 1;
                    colonne = 0;
                }
            }

            if (ligne == y && colonne == coup-1) {
                if (sens) {
                    colonne++;
                    if (colonne > 5) {
                        sens = false;
                        ligne = 0;
                        colonne = 5;
                    }
                } else {
                    colonne--;
                    if (colonne < 0) {
                        sens = true;
                        ligne = 1;
                        colonne = 0;
                    }
                }
            }
            plateau[ligne][colonne]++;
        }

        int adversaire = 1 - y;
        int graineCapture = 0;

        for (int i = 0; i < 6; i++) {
            if (plateau[adversaire][i] == 2 || plateau[adversaire][i] == 3) {
                graineCapture += plateau[adversaire][i];
                plateau[adversaire][i] = 0;
            }
        }

        mettreAJourScores(joueur, graineCapture);
        verifierFin();
        passerTour();
    }

    public boolean testFamine(Joueur joueur, int coup) {
        int[][] copiePlateau = new int[2][6];
        int graineAZero = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 6; j++) {
                copiePlateau[i][j] = plateau[i][j];
            }
        }
        jouer(joueur, coup, copiePlateau);

        if (joueur == joueurNoir) {
            for (int j = 0; j < 6; j++) {
                if (copiePlateau[0][j] == 0) {
                    graineAZero++;
                }
            }
        } else {
            for (int j = 0; j < 6; j++) {
                if (copiePlateau[1][j] == 0) {
                    graineAZero++;
                }
            }
        }

        if (graineAZero == 6) {
            passerTour();
            return true;
        }
        passerTour();
        return false;
    }

    public void mettreAJourScores(Joueur joueur, int grainesCapture) {
        // Mettre à jour les scores des joueurs
        if (joueur == joueurNoir) {
            joueurNoir.setScore(grainesCapture);
        } else {
            joueurBlanc.setScore(grainesCapture);
        }
    }

    @Override
    public void verifierFin() {
        int graineAZero = 0;
        int ligneAVerifier;
        int ligneAdversaire;
        Joueur joueurAdversaire;

        if (joueurCourant == joueurNoir) {
            ligneAVerifier = 1; // Ligne du joueur courant (Noir)
            ligneAdversaire = 0; // Ligne du joueur adverse (Blanc)
            joueurAdversaire = joueurBlanc;
        } else {
            ligneAVerifier = 0; // Ligne du joueur courant (Blanc)
            ligneAdversaire = 1; // Ligne du joueur adverse (Noir)
            joueurAdversaire = joueurNoir;
        }

        for (int j = 0; j < 6; j++) {
            if (plateau[ligneAVerifier][j] == 0) {
                graineAZero++;
            }
        }
        if (graineAZero == 6) {
            int grainesRecuperees = 0;
            for (int j = 0; j < 6; j++) {
                grainesRecuperees += plateau[ligneAdversaire][j];
                plateau[ligneAdversaire][j] = 0;
            }
            joueurAdversaire.setScore(grainesRecuperees);
            partieTermine = true;
        }
    }

    @Override
    public String toString() {
        StringBuilder resultat = new StringBuilder();

        resultat.append(joueurBlanc.getNom()).append(" (Haut): ").append(joueurBlanc.getScore()).append(" graines\n\n");

        resultat.append("    ");
        for (int i = 0; i < 6; i++) {
            resultat.append(String.format("[%2d] ", plateau[0][i]));
        }
        resultat.append("\n");

        resultat.append("     ");
        for (int i = 0; i < 6; i++) {
            resultat.append(" " + (i + 1) + "  ");
        }
        resultat.append("\n\n");

        resultat.append("     ");
        for (int i = 0; i < 6; i++) {
            resultat.append(" " + (i + 1) + "  ");
        }
        resultat.append("\n");

        resultat.append("    ");
        for (int i = 0; i < 6; i++) {
            resultat.append(String.format("[%2d] ", plateau[1][i]));
        }
        resultat.append("\n\n");

        resultat.append(joueurNoir.getNom()).append(" (Bas): ").append(joueurNoir.getScore()).append(" graines\n");

        resultat.append("\nC'est au tour de: ").append(joueurCourant.getNom()).append("\n");

        return resultat.toString();
    }
}