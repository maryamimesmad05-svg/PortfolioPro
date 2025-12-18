import java.util.List;
 abstract class RegleFraude {
	 protected String nomRegle;
     protected String messageAlerte;
     protected String niveauGravite; 
     protected List<TRANSACTION>historique;

		   
		    public RegleFraude(String nom, String message, String gravite) {
		        this.nomRegle = nom;
		        this.messageAlerte = message;
		        this.niveauGravite = gravite;
		    }

		 
		    public abstract boolean estSuspecte(TRANSACTION t);

		    public String getDetails() {
		        return "Règle : " + nomRegle + " (Niveau " + niveauGravite + ")";
		    }

		    
		    public String getMessageAlerte() { return messageAlerte; }
		    public String getNiveauGravite() { return niveauGravite; }
		    public void setHistorique(List<TRANSACTION> historique) {
		        this.historique = historique;
		    }


			public String getNomRegle() {
				return nomRegle;
			}
		    
 
}
