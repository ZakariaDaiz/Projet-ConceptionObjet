package main;

/**
 * Classe principale qui démarre le jeu avec le controleur.
 */

import controleur.AwaleControlleur;
import controleur.Controlleur;
import controleur.OthelloControleur;
import vue.Ihm;

public class Main {

    public static void main(String[] args) {
        Ihm ihm = new Ihm();

        String choixJeu = ihm.choisirJeu();
        if (choixJeu.equals("Othello")){
            Controlleur controlleur = new Controlleur(new OthelloControleur(ihm));
            controlleur.initialiserPartie();
        }else
        {
            Controlleur controlleur = new Controlleur(new AwaleControlleur(ihm));
            controlleur.initialiserPartie();
        }

    }
}
