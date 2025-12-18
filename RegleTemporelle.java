import java.util.Date;
import java.util.Calendar;

public class RegleTemporelle extends RegleFraude {

    public RegleTemporelle() {
        super("Règle Week-end / 1er Janvier",
              "Transaction effectuée pendant le week-end ou le 1er janvier",
              "eleve");
    }

    @Override
    public boolean estSuspecte(TRANSACTION t) {

        Date dateTrans = t.getDateTransaction();  
        Calendar cal = Calendar.getInstance();
        cal.setTime(dateTrans);

        
        if (estWeekEnd(cal)) return true;
        if (estJourFerie(cal)) return true;

        return false;
    }

 

    private boolean estWeekEnd(Calendar cal) {
        int jourSemaine = cal.get(Calendar.DAY_OF_WEEK);
        return (jourSemaine == Calendar.SATURDAY || jourSemaine == Calendar.SUNDAY);
    }

    private boolean estJourFerie(Calendar cal) {
        int jour = cal.get(Calendar.DAY_OF_MONTH);
        int mois = cal.get(Calendar.MONTH); // JANVIER = 0 !
        return (mois == Calendar.JANUARY && jour == 1);
    }
    
}
