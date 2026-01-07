package modele;

public interface Strategie {
    /**
     * Détermine le meilleur coup à jouer selon la stratégie
     * @param partieOthello L'état actuel de la partieOthello
     * @param joueur Joeur actuel
     * @return Le coup choisi par l'IA
     */
    Coup choisirCoup(PartieOthello partieOthello, Joueur joueur);
}