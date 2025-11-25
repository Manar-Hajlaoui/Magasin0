import java.util.ArrayList;

public class Magasin {
    private int id;
    private String nom;
    private String adresse;
    private ArrayList<Employe> employes = new ArrayList<>();

    public Magasin(int id, String nom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }

    public void ajouterEmploye(Employe e) {
        if (employes.size() < 20) employes.add(e);
    }

    public void afficher() {
        System.out.println(id + " - " + nom + " - " + adresse);
        for (Employe e : employes) System.out.println(e + " - Salaire: " + e.salaire());
    }
}
