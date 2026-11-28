package up.mi.jgm.Partie1;
import java.util.List ;
import java.util.ArrayList ;

//Classe représentant une personne, ses préférences et ses relations
public class Personne {
	
	//Attributs
	private String nom;
	private int[] preferences; //les chambres sont représentées par leur numéro
	private List<Personne> ennemis;
	private int chambre; //numéro de la chambre attribuée
	
	//Constructeur
	public Personne(String nom, int n) {
		this.nom=nom;
		preferences = new int[n]; //initialisation d'un tableau de n préférences
		ennemis = new ArrayList<Personne>();
	}
	
	//Méthodes
	//Retourne le nom de la personne
	public String getNom() {
		return nom;
	}

	//Retourne la chambre située à l'indice a des préférences
	public int getPreference(int a) {
		return preferences[a];
	}

	//Ajoute une personne à la liste des ennemis
	public void ajouterEnnemi(Personne p) {
		if(p!=this && !ennemis.contains(p)) { //on évite les relations avec soi-même et les doublons
			ennemis.add(p);
		}
	}

	//Modifie la chambre attribuée à la personne
	public void setChambre(int num) {
		chambre=num;
	}

	//Retourne la chambre attribuée à la personne
	public int getChambre() {
		return chambre;
	}

	//Retourne la liste des ennemis
	public List<Personne> getEnnemis(){
		return ennemis;
	}

	//Retourne la chambre de l'ennemi situé à l'indice a
	public int getChambreEnnemi(int a) {
		return ennemis.get(a).getChambre();
	}

	//Enregistre les préférences préalablement validées
	public void setPreferences(int[] ordre) {
		preferences = ordre;
	}

	//Vérifie si les préférences ont été renseignées
	public boolean aDesPreferences() {
		return preferences[0] != 0;
	}

	//Retourne le rang d'une chambre dans les préférences
	public int rangChambre(int chambre) {
		for(int i=0;i<preferences.length;i++) {
			if(preferences[i]==chambre) {
				return i;
			}
		}
		return -1; //la chambre n'est pas présente dans les préférences
	}

	//Détermine si la personne est jalouse
	public boolean estJalouse() {
		//On parcourt toutes les personnes qu'elle n'apprécie pas
		for(Personne p : ennemis) {
			if(rangChambre(p.getChambre())<rangChambre(chambre)) {
				return true;
			}
		}
		return false;
	}
	
}