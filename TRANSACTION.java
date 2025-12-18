
import java.util.Date;
public class TRANSACTION {
	public static int compteur=0;
	private int idTransaction ;
	private double Montant;
	private Acheteur acheteur;
	private FOURNISSEUR fournisseur;
	private Date date;
	public TRANSACTION(double montant, Acheteur acheteur, FOURNISSEUR fournisseur) {
		this.idTransaction=++compteur;
		this.Montant = montant;
		this.acheteur = acheteur;
		this.fournisseur = fournisseur;
	}
	public Date getDateTransaction() {
		return date;
	}
	public int getIdTransaction() {
		return idTransaction;
	}
	public void setIdTransaction(int idTransaction) {
		this.idTransaction = idTransaction;
	}
	public double getMontant() {
		return Montant;
	}
	public void setMontant(double montant) {
		Montant = montant;
	}
	public Acheteur getAcheteur() {
		return acheteur;
	}
	public void setAcheteur(Acheteur acheteur) {
		this.acheteur = acheteur;
	}
	public FOURNISSEUR getFournisseur() {
		return fournisseur;
	}
	public void setFournisseur(FOURNISSEUR fournisseur) {
		this.fournisseur = fournisseur;
	}
	
	
	
}
