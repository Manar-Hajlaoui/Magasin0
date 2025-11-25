public class Vendeur extends Employe {
    private double tauxDeVente;

    public Vendeur(int id, String nom, String adresse, int nbrHeures, double tauxDeVente) {
        super(id, nom, adresse, nbrHeures);
        this.tauxDeVente = tauxDeVente;
    }

    public double salaire() {
        return 450 * tauxDeVente;
    }

    public String toString() {
        return super.toString() + " - Taux vente: " + tauxDeVente;
    }
}
