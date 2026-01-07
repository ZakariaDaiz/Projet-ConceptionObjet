package controleur;

/**
 * Classe Contexte qui utilise l'interface StrategieJeu selon le design Patter Strategie
 * Permet de generaliser le projet, en ajoutant autant des differents jeux qu'on veut
 */
public class Controlleur {
    public StrategieJeu jeu;

    public Controlleur(StrategieJeu j) {
        this.jeu=j;
    }

    public void initialiserPartie(){
        jeu.initialiserPartie();
    }
}
