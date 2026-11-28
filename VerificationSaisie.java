package up.mi.jgm.Partie1;
import java.util.Scanner;

// Classe utilitaire permettant de vérifier les saisies utilisateur.
public class VerificationSaisie { 
	
  // Constructeur
  private VerificationSaisie(){
  }

  // Lit un entier compris entre deux bornes incluses.
  // return entier valide saisi par l'utilisateur
  public static int lireEntier(Scanner sc, int min, int max){
        while (true){
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max){
                    return n; //on quitte la boucle while et la fonction
                }
                System.out.println("Entrez un nombre entre " + min + " et " + max + ".");
            } catch (NumberFormatException e){
                System.out.println("Veuillez entrer un entier.");
            }
        }
    }

  // Vérifie que deux personnes existent et sont distinctes.
  // return true si les deux personnes sont valides
  public static void verifierPersonnes(Personne a, Personne b) throws ErreurSaisie {
        if (a == b){
        	throw new ErreurSaisie("Les deux personnes doivent être différentes.");
        }
    }

  // Vérifie et convertit les préférences saisies - le nombre, la validité et l'unicité des chambres
  // return tableau des préférences ou null si la saisie est incorrecte
  public static int[] verifierPreferences(String[] mots, int n) throws ErreurSaisie {
    if (mots.length - 1 != n){
      throw new ErreurSaisie("Il faut donner exactement " + n + " chambres");
    }
    int[] ordre = new int[n];
    boolean[] vu = new boolean[n+1];
    for (int i=0; i<n; i++){
      int c;
      try{
        c = Integer.parseInt(mots[i+1]);
      } catch (NumberFormatException e){
        throw new ErreurSaisie("\"" +  mots[i+1] + "\" n'est pas un entier");
      }
      if (c<1 || c>n){
        throw new ErreurSaisie("La chambre " + c + " n'existe pas.");
      }
      if (vu[c]){
        throw new ErreurSaisie("La chambre " + c + " est donnée deux fois.");
      }
      vu[c] = true;
      ordre[i] = c;
    }
    return ordre;
  }
}