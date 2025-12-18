import java.util.ArrayList;
import java.util.List;
import static java.lang.Math.sqrt;
	public class RegleMontant extends RegleFraude {
	    private double moyenne;
	    private double variance;
	    private double ecartype;
	    private double seuilsigma;
	    private List<TRANSACTION> historique = new ArrayList<TRANSACTION>();


	    public RegleMontant(){
	        super("Regle Montant",
	        		" ",
	        		"elevee");
	    }
	    double m;
	    public double Reglesigmas() {
	        for (TRANSACTION Transaction : historique) {
	            m = Transaction.getMontant();
	            moyenne += m;
	        }
	        for (TRANSACTION Transaction : historique) {
	            double k = Transaction.getMontant();
	            variance = k - m;
	        }
	        variance /= this.historique.size();
	        ecartype = sqrt(variance);

	        return moyenne+3*ecartype;
	    }
	    public boolean estSuspecte(TRANSACTION transaction){
	            return transaction.getMontant()>this.Reglesigmas();
	    }

	

}
