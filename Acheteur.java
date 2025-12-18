public class Acheteur extends EMPLOYE implements AutorisationTransaction {

    private double budgetMax;
    public Acheteur(String nom, String prenom, double budgetMax) {
        super(nom,prenom,"agent achat"); // 1. On construit la partie "Employe"
        this.budgetMax = budgetMax;
    }

    // 2. On doit obligatoirement implémenter les méthodes de l'interface
    @Override
    public boolean verifierBudget(double montant) {
        return montant <= budgetMax;
    }
    public TRANSACTION effectuerAchat(FOURNISSEUR fournisseur,float montant) {
    	
    	return  
    	
    }

    
}
