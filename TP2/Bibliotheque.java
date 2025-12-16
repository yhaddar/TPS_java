import java.util.List;

public class Bibliotheque {
    private List<Livre> livres;
    private List<Emprunt> emprunts;

    public void ajouterLivre(Livre livre){
        this.livres.add(livre);
    }

    public void ajouterEmprunt(Emprunt emprunt){
        this.emprunts.add(emprunt);
    }

    public void afficherLivres(){
        for(Livre livre : this.livres ) {
            System.out.println(livre.afficherLivre());
        }
    }

    public void afficherEmprunts(){
        for(Emprunt emprunt : this.emprunts ) {
            System.out.println(emprunt.afficherInfoEmptunt());
        }
    }

}
