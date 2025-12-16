package gestion_forms;

public class TestFormes {

    public static void main(String[] args) {
        Form cercle = new Cercle(5);
        cercle.afficher();
        System.out.println("\n");
        Form rectangle = new Rectangle(4, 3);
        rectangle.afficher();
    }

}
