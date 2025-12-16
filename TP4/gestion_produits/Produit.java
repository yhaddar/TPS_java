package gestion_produits;

public class Produit {
    private String nom;
    private double prix;

    public Produit(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public void afficherDetails(){
        System.out.println("Nom du produit: " + this.nom + " Prix du produit: " + this.prix);
    }
}
