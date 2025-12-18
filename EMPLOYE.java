
public class EMPLOYE {
	public static int compteur=0;
	private int idEmploye;
	private String nom;
	private String prenom;
	private String role;
	public EMPLOYE(String nom, String prenom, String role) {
	        this.idEmploye = ++compteur; 
	        this.nom = nom;
	        this.prenom = prenom;
	        this.role = role;
	    }
	
	
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	

}
