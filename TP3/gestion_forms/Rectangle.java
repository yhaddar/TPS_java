package gestion_forms;

public class Rectangle extends Form {
    private double longeur;
    private double largeur;

    public Rectangle(double longeur, double largeur) {
        this.longeur = longeur;
        this.largeur = largeur;
    }

    @Override
    double calculerSurface() {
        return this.longeur * this.largeur;
    }

    @Override
    double calculerPerimetre() {
        return 2 * (this.longeur + this.largeur);
    }

    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Longueur : " + this.longeur + "\nLargeur : " + this.longeur + this.calculerSurface() + "\nPérimètre : " + this.calculerPerimetre());
    }
}
