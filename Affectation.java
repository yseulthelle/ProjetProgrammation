package up.mi.jgm.Partie1;

import java.util.Scanner;

// Classe qui permet de gérer les préférences et l'affectation des chambres
public class Affectation {
	
	//Attributs
	private Groupe groupe;
	
	
	//Constructeur
	public Affectation(Groupe groupe) {
		this.groupe=groupe;
	}
	
	//Méthodes
	//Génère une affectation initiale des chambres
	public void affectationNaive() {
		int n = groupe.getTaille();
		boolean[] prise = new boolean[n]; // tableau qui indique si chaque chambre est déjà attribuée
		Personne p;
		//on parcourt toutes les personnes du groupe
		for(int i=0;i<n;i++) {
			p=groupe.getPersonne(i);
			//on parcourt les chambres dans l'ordre de préférences de la personne
			for(int j=0;j<n;j++) {
				int c=p.getPreference(j);
				//si la chambre est disponible, on l'attribue à la personne
				if(!prise[c-1]) {
					p.setChambre(c);
					prise[c-1]=true; //la chambre n'est plus disponible
					break; //on passe à la personne suivante
				}
			}
		}
	}

	//Echange les chambres de deux personnes
	public void echangerChambre(Scanner sc) throws ErreurSaisie {
		Personne a,b;
		String nom;
		// Saisie et recherche de deux personnes
		System.out.println("Entrez le nom de la première personne");
		nom=sc.nextLine().trim();
		a=groupe.recherchePersonne(nom);
		System.out.println("Entrez le nom de la deuxième personne");
		nom=sc.nextLine().trim();
		b=groupe.recherchePersonne(nom);

		//On annule l'échange si les personnes ne sont pas valides
		VerificationSaisie.verifierPersonnes(a,b);

		//On conserve temporairement la chambre de a pour effectuer l'échange
		int tmp = a.getChambre();
		a.setChambre(b.getChambre());
		b.setChambre(tmp);
	}

	//Permet de saisir les préférences d'une personne
	public void saisirPreferences(Scanner sc) throws ErreurSaisie {
		System.out.println("Entrez le nom suivi des préférences : ");
		String[] mots = sc.nextLine().trim().split("\\s+"); //on sépare le nom et les numéros de chambres saisies
		Personne p = groupe.recherchePersonne(mots[0]);
		
		int[] ordre = VerificationSaisie.verifierPreferences(mots, groupe.getTaille());
		//On enregistre les préférences seulement si elles sont valides
		if (ordre!=null){
			p.setPreferences(ordre);
		}
	}
}