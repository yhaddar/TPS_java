package gestion_animaux;

public class Animal {
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public void afficherNom() {
        System.out.println("Nom : " + this.nom);
    }
}
