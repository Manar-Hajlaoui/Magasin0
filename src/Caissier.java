public class Caissier extends Employe {
    private int numeroDeCaisse;

    public Caissier(int id, String nom, String adresse, int nbrHeures, int numeroDeCaisse) {
        super(id, nom, adresse, nbrHeures);
        this.numeroDeCaisse = numeroDeCaisse;
    }

    public double salaire() {
        if (nbrHeures <= 180) return nbrHeures * 5;
        return 180 * 5 + (nbrHeures - 180) * 5 * 1.15;
    }

    public String toString() {
        return super.toString() + " - Caisse: " + numeroDeCaisse;
    }
}
