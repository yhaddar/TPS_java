package gestion_vehicule;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<VehiculeTerrestre> vehicules = new ArrayList<>();
        vehicules.add(new Voiture());
        vehicules.add(new Moto());
        vehicules.add(null);

        try {
            for(VehiculeTerrestre vehicule: vehicules)
            {
                vehicule.seDeplacer();
                vehicule.afficherRoutes();

            }
        }catch (NullPointerException e){
            System.out.println("Le véhicule est null.");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Fin du programme.");
        }
    }
}
