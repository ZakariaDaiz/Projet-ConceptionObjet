package vue;

import javax.sound.midi.SysexMessage;
import java.util.Scanner;
/**
 * Gère toutes les iteractions avec l'utilisateur.
 */
public class  Ihm {
    private Scanner scanner;

    public Ihm() {
        scanner = new Scanner(System.in);
    }


    public String choisirJeu (){
        System.out.println("Choisir le jeu ( Othello / Awale) :");
        return scanner.nextLine();
    }
    /**
     * Demande au joueur de saisir son nom.
     * @param numJoueur Le numÃ©ro du joueur (1 ou 2).
     * @return Le nom saisi par le joueur.
     */

    public String saisirNomJoueur(int numJoueur) {
        System.out.println("Veuillez saisir le nom du joueur " + numJoueur + " :");
        return scanner.nextLine();
    }

    /**
     * Affiche un message dans la console.
     * @param message Le message Ã  afficher.
     */
    public void afficherMessage(String message) {
        System.out.println(message);
    }

    /**
     * Demande au joueur de saisir son coup.
     * @param joueur Le nom du joueur qui doit jouer.
     * @return Le coup saisi par le joueur sous forme de chaÃ®ne.
     */
    public String saisirCoup(String joueur) {
        System.out.println(joueur + ", entrez votre coup (ex: 3D) ou P pour passer :");
        return scanner.nextLine().toUpperCase();
    }


    public int saisirCoupAwale( String joueur){
        boolean inputValid = false;
        int coup = 0;
        while (!inputValid) {
            try {
                System.out.println(joueur + ", entrez le numero du trou que vous voulez :");
                coup = scanner.nextInt();
                scanner.nextLine();
                inputValid = true;
            } catch (Exception e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre.");
                scanner.nextLine();
            }
        }
        return coup;
    }


    /**
     * Demande au joueur s'il veux joeur contre l'IA
     * @return Le choix du joueur.
     */
    public String choixModalite(){
        System.out.println("Voulez vous joeur contre une IA? (y pour OUI) : ");
        return scanner.nextLine().toUpperCase();
    }

    public int choixDifficulte(){
        System.out.println("Voulez vous joeur en modalitè naif ou minimax ? (1 ou 2) : ");
        int i= scanner.nextInt();
        scanner.nextLine();
        return i;
    }

    /**
     * Affiche l'ètat actuel du plateau de jeu.
     * @param plateau Une reprÃ©sentation sous forme de chaÃ®ne du plateau.
     */
    public void afficherPlateau(String plateau) {
        System.out.println(plateau);
    }

    public void afficherCoup(String coup){ System.out.println("L'IA a joeu le coup : " + coup );}

    /**
     * Affiche le rèsultat de la partie avec le gagnant et les scores.
     * @param gagnant Le nom du joueur gagnant (ou vide si ex aequo).
     * @param scoreJ1 Score du premier joueur.
     * @param scoreJ2 Score du second joueur.
     */
    public void afficherFinDePartie(String gagnant, int scoreJ1, int scoreJ2) {
        if (gagnant.isEmpty()) {
            System.out.println("Partie terminèe : Ex aequo !");
        } else {
            System.out.println("Partie terminèe : " + gagnant + " gagne " + scoreJ1 + " - " + scoreJ2);
        }
    }

    /**
     * Demande aux joueurs s'ils souhaitent rejouer une partie.
     * @return true si les joueurs veulent rejouer, sinon false.
     */
    public boolean demanderRejouer() {
        System.out.println("Voulez-vous rejouer ? (y/n)");
        String reponse = scanner.nextLine().toLowerCase();
        return reponse.equals("y");
    }

}
