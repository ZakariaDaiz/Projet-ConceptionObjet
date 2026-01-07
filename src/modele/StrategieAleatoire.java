package modele;

import controleur.OthelloControleur;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

public class StrategieAleatoire implements Strategie{

    @Override
    /**
     * Détermine le coup à jouer pour l'IA.
     * @param joueurActuel Le joueur IA
     * @return Le coup choisi par l'IA
     *
     */ public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel) {
        Set<Coup> listeCoupPossibles = trouverCoupsPossibles(joueurActuel, partieOthello);
        if (listeCoupPossibles.isEmpty()) {
            return new Coup('P');
        } else {
            return selectionnerCoupAleatoire(listeCoupPossibles);
        }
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
     * Selection aleatoirement un coup entre les coups possibles
     * @param coups set contenant tous les coups que l'ia peut jouer
     * @return
     */
    private Coup selectionnerCoupAleatoire(Set<Coup> coups) {
        Random rand = new Random();
        int limite = rand.nextInt(coups.size());

        Iterator<Coup> iterator = coups.iterator();
        Coup coupChoisi = null;

        for (int i = 0; i <= limite; i++) {
            coupChoisi = iterator.next();
        }

        return coupChoisi;
    }
}
