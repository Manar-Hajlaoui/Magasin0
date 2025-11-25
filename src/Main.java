public class Main {
    public static void main(String[] args) {

        Magasin m1 = new Magasin(1, "Carrefour", "Centre-Ville");
        Magasin m2 = new Magasin(2, "Monoprix", "Menzah 6");

        m1.ajouterEmploye(new Caissier(1, "Ali", "Tunis", 170, 3));
        m1.ajouterEmploye(new Caissier(2, "Sami", "Ariana", 190, 4));
        m1.ajouterEmploye(new Vendeur(3, "Mouna", "Tunis", 0, 0.12));
        m1.ajouterEmploye(new Responsable(4, "Nader", "Tunis", 175, 200));

        m2.ajouterEmploye(new Caissier(5, "Rami", "Manar", 160, 2));
        m2.ajouterEmploye(new Vendeur(6, "Sara", "Ariana", 0, 0.18));
        m2.ajouterEmploye(new Vendeur(7, "Hana", "Tunis", 0, 0.15));
        m2.ajouterEmploye(new Responsable(8, "Saber", "Tunis", 190, 250));

        m1.afficher();
        System.out.println("------------");
        m2.afficher();
    }
}
