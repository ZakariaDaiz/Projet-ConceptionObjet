package controleur;

import modele.*;
import vue.Ihm;

/**
 * Gère le démarrage, le déroulement et la fin de la partieOthello.
 */

public class OthelloControleur implements StrategieJeu {
    private PartieOthello partieOthello;
    private Ihm vue;
    public static final int taille = 4;

    public OthelloControleur(Ihm vue) {
        this.vue = vue;
    }

    /**
     * Initialise une nouvelle partieOthello.
     * La taille est dynamique et peux etre changèe avec la variable taille
     * Lance la partieOthello
     */
    public void initialiserPartie() {
        vue.afficherMessage("Bienvenue dans Othello !");
        String nomJoueur1 = vue.saisirNomJoueur(1);
        Joueur joueurNoir = new Joueur(nomJoueur1, 'N');

        initialiserJoueurs(joueurNoir);
        jouerPartie();
    }

    /**
     * Initialise les joueurs de la partieOthello selon le mode de jeu choisi.
     * @param joueurNoir Le joueur noir déjà créé
     */
    private void initialiserJoueurs(Joueur joueurNoir) {
        String choix = vue.choixModalite();
        if (choix.equals("Y")) {
            // On initialise l'IA comme joeur Blanc avec la modalite
            int modalite= vue.choixDifficulte();
            Joueur joueurBlanc = new Joueur("IA", 'B', modalite);
            this.partieOthello = new PartieOthello(taille, joueurBlanc, joueurNoir);
        } else {
            String nomJoueur2 = vue.saisirNomJoueur(2);
            Joueur joueurBlanc = new Joueur(nomJoueur2, 'B');
            this.partieOthello = new PartieOthello(taille, joueurBlanc, joueurNoir);
        }
    }

    /**
     * Gere le deroulement de la partieOthello tour par tour.
     */
    public void jouerPartie() {
        // Boucle tant que la partieOthello n'est pas terminée
        while (!partieOthello.estTerminee()) {
            vue.afficherPlateau(partieOthello.toString());
            Joueur joueurActuel = partieOthello.getJoueurCourant();
            if (joueurActuel.getNom().equals("IA")) {
                Strategie strategie;

                if(joueurActuel.getModalite()==1){
                    strategie = new StrategieAleatoire();
                }
                else {
                    strategie = new StrategieMiniMax();
                }

                IA ia = new IA(joueurActuel,strategie);
                Coup coupIa= ia.choisirCoup(partieOthello,joueurActuel);
                vue.afficherCoup(coupIa.toString());
                partieOthello.jouerCoup(coupIa);

            } else {
                jouerCoupHumain(joueurActuel);
            }
        }
        afficherResultat();
    }

    /**
     * Gère le tour de jeu d'un joueur humain.
     * @param joueurActuel Le joueur humain
     */
    private void jouerCoupHumain(Joueur joueurActuel) {
        boolean coupValide = false;

        while (!coupValide) {
            String saisie = vue.saisirCoup(joueurActuel.getNom());

            if (saisie.equals("P")) {
                coupValide = traiterCoupPasser();
                if (!coupValide) {
                    vue.afficherMessage("Vous pouvez jouer!");
                }
            } else {
                Coup coup = Coup.creerCoup(saisie, taille);
                if (coup == null) {
                    vue.afficherMessage("Format invalide, veuillez entrer dans ce format '3D'.");
                } else if (partieOthello.jouerCoup(coup)) {
                    coupValide = true;
                } else {
                    vue.afficherMessage("Coup invalide, veuillez réessayer.");
                }
            }
        }
    }

    /**
     * Traite la demande de passer son tour.
     * @return true si le coup est valide, false sinon
     */
    private boolean traiterCoupPasser() {
        if (!partieOthello.peutJouer()) {
            Coup coup = new Coup('P');
            partieOthello.jouerCoup(coup);
            return true;
        } else {
            vue.afficherMessage("Vous pouvez jouer!");
            return false;
        }
    }

    /**
     * Affiche le resultat de la partieOthello et propose de rejouer.
     */
    public void afficherResultat() {
        Joueur gagnant = partieOthello.joueurGagnant();
        int scoreJ1 = partieOthello.getScore(partieOthello.getJoueurNoir());
        int scoreJ2 = partieOthello.getScore(partieOthello.getJoueurBlanc());

        vue.afficherPlateau(partieOthello.toString());

        if (gagnant == null) {
            vue.afficherFinDePartie("", scoreJ1, scoreJ2);
        } else {
            vue.afficherFinDePartie(gagnant.getNom(), scoreJ1, scoreJ2);
            gagnant.setNbPartiesGagnes();
        }

        if (proposerNouvellePartie()) {
            jouerPartie();
        } else {
            afficherStatistiquesFinales();
        }
    }

    /**
     * Propose une nouvelle partieOthello et la prépare si le joueur accepte.
     * @return true si le joueur veut rejouer, false sinon
     */
    public boolean proposerNouvellePartie() {
        if (vue.demanderRejouer()) {
            partieOthello.getJoueurNoir().resetScore();
            partieOthello.getJoueurBlanc().resetScore();
            this.partieOthello = new PartieOthello(taille, partieOthello.getJoueurBlanc(), partieOthello.getJoueurNoir());
            vue.afficherMessage(partieOthello.getJoueurNoir().toString());
            vue.afficherMessage(partieOthello.getJoueurBlanc().toString());
            return true;
        }
        return false;
    }

    /**
     * Affiche les statistiques finales de la partieOthello.
     */
    public void afficherStatistiquesFinales() {
        vue.afficherMessage(partieOthello.getJoueurNoir().toString());
        vue.afficherMessage(partieOthello.getJoueurBlanc().toString());
        vue.afficherMessage("Merci d'avoir joué à Othello !");
    }
}