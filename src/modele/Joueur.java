package modele;

/**
 * Représente un joueur.
 * Stocke les informations du joeur et permet de les recuperer.
 */

public class Joueur {

    private String nom;
    private char couleur;
    private int nbPartiesGagnees;
    private int difficulte;
    private int score;

    public Joueur(String nom, char couleur){
        this.nom = nom;
        this.couleur=couleur;
        this.nbPartiesGagnees=0;
    }

    public Joueur(String nom, char couleur, int difficulte){
        this.nom = nom;
        this.couleur=couleur;
        this.nbPartiesGagnees=0;
        this.difficulte = difficulte;
    }


    public String getNom(){ return nom;}

    public char getCouleur(){ return couleur;}

    public int getModalite(){ return this.difficulte;}

    public int getScore(){ return score;}

    public void resetScore() { this.score = 0; }
    public void setScore(int score) { this.score= this.score+score; }

    public void setNbPartiesGagnes(){this.nbPartiesGagnees=this.nbPartiesGagnees+1;}

    public String toString(){
        return "Joeur : " + nom + " Couleur : " + couleur + " PartieOthello Gagnèes : " + nbPartiesGagnees;
    }
}
