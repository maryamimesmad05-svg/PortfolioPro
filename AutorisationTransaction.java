public interface AutorisationTransaction {
    void effectuerAchat(double montant);
    boolean verifierBudget(double montant);
}