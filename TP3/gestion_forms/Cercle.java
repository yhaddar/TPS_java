package gestion_forms;

public class Cercle extends Form {
    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    @Override
    double calculerSurface() {
        return Math.PI * Math.pow(this.rayon, 2);
    }

    @Override
    double calculerPerimetre() {
        return 2 * Math.PI * this.rayon;
    }

    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Rayon : " + this.rayon + "\nSurface : " + this.calculerSurface() + "\nPérimètre : " + this.calculerPerimetre());
    }
}
