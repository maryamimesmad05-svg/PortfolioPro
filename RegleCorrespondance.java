import java.util.ArrayList;
import java.util.List;
public class RegleCorrespondance extends RegleFraude {
	private List<TRANSACTION> historique = new ArrayList<>();
    
    public RegleCorrespondance() {
        super("REGLE_CORRESPONDANCE",
              "Doublons ou fantômes : même montant, même date, même fournisseur ou même RIB",
              "élevée");
    }
    public boolean estSuspecte(TRANSACTION t) {
    	for (TRANSACTION tx : historique) {
    		if (tx.getMontant() == t.getMontant()
    			    && tx.getDateTransaction().equals(t.getDateTransaction())
    			    && tx.getFournisseur().getidFournisseur()==(t.getFournisseur().getidFournisseur())) {
    			    return true;
    			}

    	}
    	for (TRANSACTION tx : historique) {
    		if( tx.getFournisseur().getRIB()==t.getFournisseur().getRIB() 
    				&& tx.getFournisseur().getidFournisseur()==t.getFournisseur().getidFournisseur()) {
    			return true;
    		}
    	}
    	historique.add(t);
    	return false;
    	
    	
    }
    
    
    

}
