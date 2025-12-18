
public class FOURNISSEUR  {
	private String adresse;
	private int RIB;
	private String emailContact;
	private String telephone;
	private  int idFournisseur;
	FOURNISSEUR(String adresse,int RIB,String emailContact,String telephone,int idFournisseur){
		this.adresse=adresse;
		this.RIB=RIB;
		this.emailContact=emailContact;
		this.telephone=telephone;
		this.idFournisseur=idFournisseur;
	}
	public int getidFournisseur() {
		return idFournisseur;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public int getRIB() {
		return RIB;
	}
	public void setRIB(int rIB) {
		RIB = rIB;
	}
	public String getEmailContact() {
		return emailContact;
	}
	public void setEmailContact(String emailContact) {
		this.emailContact = emailContact;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	
	

}
