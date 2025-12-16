package gestion_forms;

abstract class Form {
    abstract double calculerSurface();

    abstract double calculerPerimetre();

    void afficher(){
        System.out.println("Forme : " + getClass().getSimpleName());
    };
}
