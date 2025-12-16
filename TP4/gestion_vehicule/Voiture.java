package gestion_vehicule;

public class Voiture extends VehiculeTerrestre {
    @Override
    public void seDeplacer() {
        System.out.println("Je roule sur quatre roues.");
    }
}
