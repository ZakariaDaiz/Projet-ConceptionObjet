package controleur;

import modele.Joueur;
import modele.PartieAwale;
import modele.PartieOthello;
import vue.Ihm;

public class AwaleControlleur implements StrategieJeu {

    private PartieAwale partieAwale;
    private final Ihm vue;

    public AwaleControlleur(Ihm vue) {
        this.vue = vue;
    }
    @Override
    /**
     * Initialise une nouvelle partieOthello.
     * La taille est dynamique et peut etre changèe avec la variable taille
     * Lance la partieOthello
     */
    public void initialiserPartie() {
        vue.afficherMessage("Bienvenue dans Awale !");
        initialiserJoueurs();
        jouerPartie();
    }

    /**
     * Initialise les joueurs de la partieOthello selon le mode de jeu choisi.
     */
    private void initialiserJoueurs( ) {
        String nomJoueur1 = vue.saisirNomJoueur(1);
        Joueur joueurNoir = new Joueur(nomJoueur1, 'N');

        String nomJoueur2 = vue.saisirNomJoueur(2);
        Joueur joueurBlanc = new Joueur(nomJoueur2, 'B');
        this.partieAwale = new PartieAwale(joueurBlanc, joueurNoir);
    }

    public void jouerPartie() {
        // Boucle tant que la partieOthello n'est pas terminée
        while (!partieAwale.estTerminee()) {
            vue.afficherPlateau(partieAwale.toString());
            Joueur joueurActuel = partieAwale.getJoueurCourant();
            jouerCoup(joueurActuel);
        }
        afficherResultat();
    }


    public void jouerCoup( Joueur joueurCourant){
        boolean coupValide = false;

        while (!coupValide) {
            int coup = vue.saisirCoupAwale(joueurCourant.getNom());
            if (partieAwale.controleCoup(joueurCourant, coup)) {
                partieAwale.jouer(joueurCourant, coup, partieAwale.getPlateau());
                coupValide= true;
            } else {
                vue.afficherMessage("Coup invalide, veuillez réessayer !");
            }
        }
    }

    public void afficherResultat() {
        Joueur gagnant = partieAwale.joueurGagnant();
        int scoreJ1 = partieAwale.getScore(partieAwale.getJoueurNoir());
        int scoreJ2 = partieAwale.getScore(partieAwale.getJoueurBlanc());

        vue.afficherPlateau(partieAwale.toString());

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
    public boolean proposerNouvellePartie() {
        if (vue.demanderRejouer()) {
            partieAwale.getJoueurNoir().resetScore();
            partieAwale.getJoueurBlanc().resetScore();
            this.partieAwale = new PartieAwale(partieAwale.getJoueurBlanc(), partieAwale.getJoueurNoir());
            vue.afficherMessage(partieAwale.getJoueurNoir().toString());
            vue.afficherMessage(partieAwale.getJoueurBlanc().toString());
            return true;
        }
        return false;
    }

    /**
     * Affiche les statistiques finales de la partieOthello.
     */
    public void afficherStatistiquesFinales() {
        vue.afficherMessage(partieAwale.getJoueurNoir().toString());
        vue.afficherMessage(partieAwale.getJoueurBlanc().toString());
        vue.afficherMessage("Merci d'avoir joué à Awale !");
    }

}
