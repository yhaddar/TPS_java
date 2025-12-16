package gestion_produits;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter le nom du product :");
        String nom = sc.nextLine();

        System.out.println("Enter le price du product :");
        int prix = sc.nextInt();

        try {

            if(prix <= 0){
                throw new PrixInvalideException("Erreur : Le prix du produit " + nom + " est invalide.");
            }else {
                List<Produit> produits = new ArrayList<Produit>();
                produits.add(new Produit("product 1", 120.0));
            }

        }catch (PrixInvalideException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Traitement terminé.");
        }
    }
}
