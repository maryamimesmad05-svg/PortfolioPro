import java.util.List;

public class DetectionFraude {

    private List<RegleFraude> regles;
    private List<TRANSACTION> historique;

    public DetectionFraude(List<RegleFraude> regles, List<TRANSACTION> historique) {
        this.regles = regles;
        this.historique = historique;
    }

    public void analyser(TRANSACTION t) throws SuspicionFraudeException {

        for (RegleFraude regle : regles) {

            // Donner l'historique si la règle en a besoin
            regle.setHistorique(historique);

            // Si la règle détecte une fraude → STOP
            if (regle.estSuspecte(t)) {
                throw new SuspicionFraudeException("❌ Transaction bloquée : fraude détectée par → " + regle.getNomRegle());
            }
        }

        // Si aucune règle n’a détecté de fraude → la transaction passe
        historique.add(t);
    }
}
