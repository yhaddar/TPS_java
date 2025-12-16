import java.util.List;

class main {
    public static void main(String[] args) {

        Address address = new Address();
        System.out.println(address.toString());
        System.out.println(address.afficher());

        System.out.println("------------------------");

        Etudient etudient = new Etudient();
        Etudient etudient2 = new Etudient("fd41", "reda", "settat");
        System.out.println(etudient.toString());
        System.out.println(etudient.afficherCoordonnees());
        System.out.println(etudient.getNumero());

        InfoS5 infoS5 = new InfoS5("big data", List.of(etudient, etudient2));
        infoS5.afficherListe();
    }
}