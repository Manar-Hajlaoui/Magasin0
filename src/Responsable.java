public class Responsable extends Employe {
    private double prime;

    public Responsable(int id, String nom, String adresse, int nbrHeures, double prime) {
        super(id, nom, adresse, nbrHeures);
        this.prime = prime;
    }

    public double salaire() {
        if (nbrHeures <= 160) return nbrHeures * 10 + prime;
        return 160 * 10 + (nbrHeures - 160) * 10 * 1.20 + prime;
    }

    public String toString() {
        return super.toString() + " - Prime: " + prime;
    }
}
