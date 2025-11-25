public class Employe {
    protected int id;
    protected String nom;
    protected String adresse;
    protected int nbrHeures;

    public Employe(int id, String nom, String adresse, int nbrHeures) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.nbrHeures = nbrHeures;
    }

    public double salaire() {
        return 0;
    }

    public String toString() {
        return id + " - " + nom + " - " + adresse + " - " + nbrHeures + "h";
    }
}
