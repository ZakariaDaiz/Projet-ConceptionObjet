package modele;

import controleur.OthelloControleur;

import java.util.HashSet;
import java.util.Set;

public class StrategieMiniMax implements Strategie{

    /**
    * Détermine le coup à jouer pour l'IA.
    * @param joueurActuel Le joueur IA
    * @return Le coup choisi par l'IA
    *
    **/
    @Override
    public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel){
        Coup meilleurCoup = null;
        int meilleurScore = -1000;
        Set<Coup> coupsPossibles = trouverCoupsPossibles(partieOthello.getJoueurCourant(), partieOthello);

        for (Coup c : coupsPossibles) {
            PartieOthello nouvellePartieOthello = copierPartie(partieOthello);
            nouvellePartieOthello.jouerCoup(c);

            int scoreMinimax = minimax(nouvellePartieOthello,4,false);

            if (scoreMinimax > meilleurScore) {
                meilleurScore = scoreMinimax;
                meilleurCoup = c;
            }
        }
        return meilleurCoup;
    }

    /**
     * Algorithme de MiniMax qui determine le meilleur coup à joeur
     * @param partieOthello Etat de la partieOthello sur laquelle l'algorithme applique le coup (elle est different de la partieOthello principale sur laquelle le jeu se deroule)
     * @param profondeur Profondeur utilise pour arreter la recherche
     * @param estMax True = tour de l'ia, False = tour du jouer
     * @return
     */
    public int minimax(PartieOthello partieOthello, int profondeur, Boolean estMax){
        if(profondeur==0 || partieOthello.estTerminee()) {
            return evaluation(partieOthello);
        }

        // tour de l'IA
        if (estMax) {
            int meilleurScore = -1000;
            Set<Coup> coupsPossibles = trouverCoupsPossibles(partieOthello.getJoueurCourant(), partieOthello);
            if(coupsPossibles.isEmpty())
            {
                Coup c = new Coup('P');
                PartieOthello nouvellePartieOthello = copierPartie(partieOthello);

                nouvellePartieOthello.jouerCoup(c);

                int scoreMinimax = minimax(nouvellePartieOthello,profondeur-1, false);
                meilleurScore = Math.max(meilleurScore, scoreMinimax);
                return meilleurScore;
            }else {
                for (Coup c : coupsPossibles) {

                    PartieOthello nouvellePartieOthello = copierPartie(partieOthello);

                    nouvellePartieOthello.jouerCoup(c);

                    int scoreMinimax = minimax(nouvellePartieOthello, profondeur - 1, false);
                    meilleurScore = Math.max(meilleurScore, scoreMinimax);
                }
                return meilleurScore;
            }
        }
        // Tour du joeur
        else {
            int meilleurScore = +1000;
            Set<Coup> coupsPossibles = trouverCoupsPossibles(partieOthello.getJoueurCourant(), partieOthello);

            if(coupsPossibles.isEmpty())
            {
                Coup c = new Coup('P');
                PartieOthello nouvellePartieOthello = copierPartie(partieOthello);

                nouvellePartieOthello.jouerCoup(c);

                int scoreMinimax = minimax(nouvellePartieOthello,profondeur-1, true);
                meilleurScore = Math.max(meilleurScore, scoreMinimax);
                return meilleurScore;
            }else {
                for (Coup c : coupsPossibles) {

                    PartieOthello nouvellePartieOthello = copierPartie(partieOthello);

                    nouvellePartieOthello.jouerCoup(c);

                    int scoreMinimax = minimax(nouvellePartieOthello, profondeur - 1, true);
                    meilleurScore = Math.max(meilleurScore, scoreMinimax);
                }
                return meilleurScore;
            }
        }
    }

    /**
     * Fonction d'evaluation utilisé pour decider comment evaluer l'etat de la partieOthello pour determiner le meilleur coup
     * @param partieOthello Etat de la partieOthello
     * @return
     */
    public int evaluation(PartieOthello partieOthello){
        int scoreMinimax=0;
        if (partieOthello.estTerminee()) {
            Joueur gagnant = partieOthello.joueurGagnant();
            if (gagnant == null) {
                return 0;
            }

            if (gagnant.getCouleur() == 'B') {
                return 1000;
            } else {
                return -1000;
            }
        }
        else {
            int courant = partieOthello.getJoueurCourant().getCouleur() == 'B'? 2:1 ;
            int[][] plat = partieOthello.getPlateau();

            if ( plat[0][0]==courant){
                scoreMinimax+=11;
            }

            if ( plat[0][OthelloControleur.taille -1]==courant){
                scoreMinimax+=11;
            }

            if ( plat[OthelloControleur.taille-1][0]==courant){
                scoreMinimax+=11;
            }

            if ( plat[OthelloControleur.taille-1][OthelloControleur.taille-1]==courant){
                scoreMinimax+=11;
            }

            for (int i = 1; i < OthelloControleur.taille-1; i++) {
                if (plat[i][0]== courant) {
                    scoreMinimax+=6;
                }
            }

            for (int i = 1; i < OthelloControleur.taille-1; i++) {
                if (plat[0][i]== courant) {
                    scoreMinimax+=6;
                }
            }

            for (int i = 1; i < OthelloControleur.taille-1; i++) {
                if (plat[i][OthelloControleur.taille-1]== courant) {
                    scoreMinimax+=6;
                }
            }

            for (int i = 1; i < OthelloControleur.taille-1; i++) {
                if (plat[OthelloControleur.taille-1][i]== courant) {
                    scoreMinimax+=6;
                }
            }

            for (int i = 1; i < OthelloControleur.taille-1; i++) {
                for (int j = 1; j < OthelloControleur.taille-1; j++) {
                    if (plat[i][j]== courant) {
                        scoreMinimax+=1;
                    }
                }
            }

        }
        return scoreMinimax;
    }
    /**
     * Trouve tous les coups possibles pour un joueur.
     * @param joueur Le joueur pour lequel on cherche les coups
     * @return Un ensemble des coups possibles
     */
    private Set<Coup> trouverCoupsPossibles(Joueur joueur, PartieOthello partieOthello) {
        Set<Coup> listeCoupPossibles = new HashSet<>();

        for (int i = 0; i < OthelloControleur.taille; i++) {
            for (int j = 0; j < OthelloControleur.taille; j++) {
                Coup coup = new Coup(i + 1, (char)('A' + j));
                if (partieOthello.estValide(coup, joueur)) {
                    listeCoupPossibles.add(coup);
                }
            }
        }
        return listeCoupPossibles;
    }

    /**
     * Copie la partieOthello pour creer des copies sur laquelle l'algorithme peut tester les coups sans aller modifier la partieOthello originel
     * @param partieOthello PartieOthello à copier
     * @return Une nouvelle instance de partieOthello sur laquelle on peut tester les coups
     */
    public PartieOthello copierPartie(PartieOthello partieOthello){
        PartieOthello copie = new PartieOthello(OthelloControleur.taille, partieOthello.getJoueurBlanc(), partieOthello.getJoueurNoir());

        for (int i = 0; i < OthelloControleur.taille; i++) {
            for (int j = 0; j < OthelloControleur.taille; j++) {
                copie.plateau[i][j] = partieOthello.plateau[i][j];
            }
        }

        if (partieOthello.getJoueurCourant() == partieOthello.getJoueurNoir()) {
            copie.setJoueurCourant(copie.getJoueurNoir());
        } else {
            copie.setJoueurCourant(copie.getJoueurBlanc());
        }
        copie.getJoueurBlanc().setScore(partieOthello.getJoueurNoir().getScore());
        copie.getJoueurNoir().setScore(partieOthello.getJoueurBlanc().getScore());

        copie.setTermine(partieOthello.estTerminee());

        return copie;
    }
}
