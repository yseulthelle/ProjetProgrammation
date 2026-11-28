package up.mi.jgm.Partie1;
import java.util.Scanner;

// Classe principale qui permet de lancer le programme
public class Main {

	// Initialise le groupe et lance les deux menus du programme successivement
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrez le nombre de personnes dans le groupe (1 à 26) : ");
		int n = VerificationSaisie.lireEntier(sc, 1, 26);

		Groupe groupe = new Groupe(n);
		Menu menu = new Menu(groupe);
		menu.afficherMenu1(sc);
		menu.afficherMenu2(sc);
		sc.close();
	}

}