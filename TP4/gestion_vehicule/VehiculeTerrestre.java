package gestion_vehicule;

public abstract class VehiculeTerrestre implements Vehicule {
    private int nombreRoues;

    void afficherRoutes(){
        System.out.println("nombre roues: " + this.nombreRoues);
    }
}
