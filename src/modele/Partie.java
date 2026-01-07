package modele;

/**
 * Classe abstraite représentant une partie de jeu.
 * Contient les attributs et méthodes communs à tous les jeux.
 */
public abstract class Partie {
    protected int[][] plateau;
    protected Joueur joueurCourant;
    protected Joueur joueurNoir;
    protected Joueur joueurBlanc;
    protected boolean partieTermine;

    /**
     * Constructeur qui initialise les joueurs et le plateau.
     *
     * @param joueurBlanc Le joueur blanc
     * @param joueurNoir Le joueur noir
     */
    public Partie(Joueur joueurBlanc, Joueur joueurNoir) {
        this.joueurBlanc = joueurBlanc;
        this.joueurNoir = joueurNoir;
        this.joueurCourant = joueurNoir;
        this.partieTermine = false;

    }

    /**
     * Initialise le plateau de jeu selon les règles spécifiques du jeu.
     */
    public abstract void initialiserPlateau();

    /**
     * Obtient le joueur noir.
     *
     * @return Le joueur noir
     */
    public Joueur getJoueurNoir() {
        return joueurNoir;
    }

    /**
     * Obtient le joueur blanc.
     *
     * @return Le joueur blanc
     */
    public Joueur getJoueurBlanc() {
        return joueurBlanc;
    }

    /**
     * Obtient le joueur courant.
     *
     * @return Le joueur courant
     */
    public Joueur getJoueurCourant() {
        return joueurCourant;
    }

    /**
     * Définit le joueur courant.
     *
     * @param joueurCourant Le nouveau joueur courant
     */
    public void setJoueurCourant(Joueur joueurCourant) {
        this.joueurCourant = joueurCourant;
    }

    /**
     * Vérifie si la partie est terminée.
     *
     * @return vrai si la partie est terminée, sinon faux
     */
    public boolean estTerminee() {
        return partieTermine;
    }

    /**
     * Définit si la partie est terminée.
     *
     * @param termine vrai si la partie est terminée, sinon faux
     */
    public void setTermine(boolean termine) {
        this.partieTermine = termine;
    }

    /**
     * Passe le tour au joueur suivant.
     */
    public void passerTour() {
        joueurCourant = (joueurCourant == joueurNoir) ? joueurBlanc : joueurNoir;
    }

    public int[][] getPlateau() {
        return plateau;
    }

    /**
     * Détermine le joueur gagnant de la partie.
     *
     * @return Le joueur gagnant, ou null en cas d'égalité ou si la partie n'est pas terminée
     */
    public Joueur joueurGagnant() {
        if (!partieTermine) {
            return null;
        }

        if (joueurNoir.getScore() > joueurBlanc.getScore()) {
            return joueurNoir;
        } else if (joueurBlanc.getScore() > joueurNoir.getScore()) {
            return joueurBlanc;
        } else {
            return null;
        }
    }

    /**
     * Obtient le score d'un joueur.
     *
     * @param joueur Le joueur dont on veut le score
     * @return Le score du joueur
     */
    public int getScore(Joueur joueur) {
        return joueur.getScore();
    }

    /**
     * Vérifie si la partie est terminée.
     * Cette méthode doit être implémentée par les sous-classes pour vérifier
     * les conditions de fin de partie spécifiques à chaque jeu.
     */
    public abstract void verifierFin();

    /**
     * Retourne une représentation textuelle de l'état actuel de la partie.
     *
     * @return une chaîne de caractères représentant le plateau de jeu
     */
    @Override
    public abstract String toString();
}