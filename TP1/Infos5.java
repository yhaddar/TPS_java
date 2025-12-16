import java.util.List;

public class InfoS5 {
    private String nomfiliear;
    private List<Etudient> listEtudient; 

    public InfoS5(String nomfiliear, List<Etudient> etudients){
        this.nomfiliear = nomfiliear;
        this.listEtudient = etudients;
    }

    public InfoS5(){
        this.nomfiliear = "big data";
        this.listEtudient = List.of(new Etudient("12458", "etudient 1", "el jadida"), new Etudient("124588", "etudient 2", "el jadida"));
    }

    public InfoS5(InfoS5 infoS5){
        this.nomfiliear = infoS5.nomfiliear;
        this.listEtudient = infoS5.listEtudient;
    }

    public String getNomFiliere() {
        return nomfiliear;
    }

    public void setNomFiliere(String nomFiliere) {
        this.nomfiliear = nomFiliere;
    }

    public List<Etudient> getListEtudient() {
        return listEtudient;
    }

    public void setListEtudient(List<Etudient> listEtudient) {
        this.listEtudient = listEtudient;
    }

    public void afficherFiliere() {
        System.out.println("Filière: " + this.nomfiliear);
    }

    public void afficherListe() {
        System.out.println("Liste des étudiants:");
        for (Etudient e : listEtudient) {
            System.out.println(e);
        }
    }

    public void afficherTotalEtudiants() {
        System.out.println("Total étudiants: " + listEtudient.size());
    }

    public void ajouterEtudiant(Etudient etudient) {
        listEtudient.add(etudient);
        System.out.println("Étudiant ajouté: " + etudient.getNom());
    }

}