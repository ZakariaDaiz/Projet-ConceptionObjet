package modele;

/**
 * Classe Contexte qui utilise l'interface Strategie selon le design Patter Strategie
 */
public class IA {

    private Strategie strategie;
    private Joueur joueur;

    /**
     * Constructeur de la classe IA
     * @param joueur l'IA
     * @param strategie la strategie que l'ia doit utiliser pour chosir son coup. Elle est choisi par l'utilisateur
     */
    public IA(Joueur joueur, Strategie strategie) {
        this.joueur = joueur;
        this.strategie = strategie;
    }

    /**
     * Choisi le coup que l'ia va joeur selon la strategie
     * @param partieOthello Etat de la partieOthello
     * @param joueurActuel Joueur Actuel
     * @return Le coup choisi par la strategie
     */
    public Coup choisirCoup(PartieOthello partieOthello, Joueur joueurActuel) {
        return strategie.choisirCoup(partieOthello,joueurActuel);
    }

    public Joueur getJoueur() {
        return joueur;
    }
}
