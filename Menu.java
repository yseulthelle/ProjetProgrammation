package up.mi.jgm.Partie1;

import java.util.Scanner;

//Classe permettant de gérer les menus du programme.
public class Menu {
	
	//Attributs
	private Groupe groupe;
	private Affectation affectation;
	
	//Constructeur
	public Menu(Groupe groupe) {
		this.groupe=groupe;
		affectation=new Affectation(groupe);
	}
	
	//Méthodes

	// Affiche le menu de configuration du groupe.
	public void afficherMenu1(Scanner sc) {
		int choix=0;
		// On affiche le menu tant que la configuration n'est pas terminée
		while(choix!=3) {
			System.out.println("Que voulez-vous faire ?");
			System.out.println("1. Ajouter une relation entre deux personnes");
			System.out.println("2. Ajouter les préférences d'une personne");
			System.out.println("3. Fin");
			System.out.println("Votre réponse : ");
			choix=VerificationSaisie.lireEntier(sc, 1, 3); // on vérifie que le choix est compris entre 1 et 3
			try {
				switch(choix) {
				case 1 :
					Personne a,b;
					String nom;
					System.out.print("Entrez le nom de la première personne : ");
					nom=sc.nextLine();
					a=groupe.recherchePersonne(nom);
					System.out.print("Entrez le nom de la deuxième personne (qu'elle déteste) : ");
					nom=sc.nextLine();
					b=groupe.recherchePersonne(nom);
					
					// on ajoute la relation si les deux personnes existent et sont distinctes
					VerificationSaisie.verifierPersonnes(a,b);
					groupe.ajouterRelation(a, b);
					break;
				case 2:
					affectation.saisirPreferences(sc);
					break;
				case 3 : 
					// on vérifie que toutes les personnes ont renseigné leur préférences
					String manquants = groupe.personnesSansPreferences();
					if (!manquants.isEmpty()) {
						System.out.println("Préférences absentes ou incomplètes pour : " + manquants);
						choix = 0; // on reste dans le menu
					}
					break;				
				}
			}catch(ErreurSaisie e) {
				System.out.println(e.getMessage());
			}
		}
			
	}

	// Affiche le menu de gestion des affectations.
	public void afficherMenu2(Scanner sc) {
		int choix=0;
		affectation.affectationNaive();
		groupe.afficherAffectations();
		// On affiche le menu jusqu'à ce que l'utilisateur choisisse de quitter
		while(choix!=3) {
			System.out.println("Que voulez-vous faire ?");
			System.out.println("1. Échanger les chambres de deux personnes");
			System.out.println("2. Afficher le nombre de personnes jalouses");
			System.out.println("3. Fin");
			System.out.println("Votre réponse : ");
			choix=VerificationSaisie.lireEntier(sc, 1, 3); // validation du choix de l'utilisateur
			
			try {
				switch(choix) {
				case 1 :
						// échange des chambres de deux personnes
					affectation.echangerChambre(sc);
					break;
				case 2 :
						// Calcul et affichage du coût de l'affectation actuelle
					System.out.println("Il y a "+ groupe.nombreJalouses() + " personne(s) jalouse(s)");
					break;
				case 3 :
					break;				
				}
			}catch(ErreurSaisie e){
				System.out.println(e.getMessage());
			}
			groupe.afficherAffectations(); //on affiche l'affectation actuelle après chaque action
		}
			
	}
}