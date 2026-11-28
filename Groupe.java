package up.mi.jgm.Partie1;

import java.util.List;
import java.util.ArrayList;

public class Groupe {
	
	//Attributs
	private List<Personne> personnes;
	
	//Consructeur
	public Groupe(int n) {
		personnes = new ArrayList<Personne>();
		//on crée n personnes nommées par les lettres de l'alphabet
		for (int i = 0; i < n; i++) {
			personnes.add(new Personne(String.valueOf((char) ('A' + i)), n));
		}
	}
	
	//Méthodes
	//Ajoute une relation entre deux personnes
	public void ajouterRelation(Personne a, Personne b) {
		a.ajouterEnnemi(b);
		b.ajouterEnnemi(a);
	}

	//Recherche une personne à partir de son nom
	public Personne recherchePersonne(String nom) throws ErreurSaisie {
		for(Personne p : personnes) {
			if(p.getNom().equals(nom)) {
				return p;
			}
		}
		
		throw new ErreurSaisie("La personne " + nom + " n'a pas été trouvée");
	}

	//Retourne la personne située à l'indice a
	public Personne getPersonne(int a) {
		return personnes.get(a);
	}

	//Calcule le nombre de personnes jalouses
	public int nombreJalouses() {
		int nb=0;
		for(Personne p : personnes) {
			if(p.estJalouse()) {
				nb++;
			}
		}
		return nb;
	}

	//Retourne le nombre de personnes dans le groupe
	public int getTaille() {
		return personnes.size();
	}

	//Affiche l'affectation actuelle des chambres
	public void afficherAffectations() {
		for(Personne p : personnes) {
			System.out.println(p.getNom() + " : " + p.getChambre());
		}
	}

	//Retourne les noms des personnes sans préférences renseignées
	public String personnesSansPreferences() {
		String res = "";
		for (Personne p : personnes) {
			if (!p.aDesPreferences()) {
				res += p.getNom() + " ";
			}
		}
		return res;
	}
	
	
}