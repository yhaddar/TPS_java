package gestion_animaux;

public class Canard extends Animal implements Nageur, Volant {
    public Canard(String nom){
        super(nom);
    }


    @Override
    public void voler() {
        System.out.println(nom + "Nageur");
    }

    @Override
    public void nager() {
        System.out.println(nom + "Nageur");
    }
}
