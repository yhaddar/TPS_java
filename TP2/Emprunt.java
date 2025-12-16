public class Emprunt {
    private String nom;
    private String prenom;
    private int idEmprunt;

    public Emprunt(String nom, String prenom, int idEmprunt) {
        this.nom = nom;
        this.prenom = prenom;
        this.idEmprunt = idEmprunt;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getIdEmprunt() {
        return idEmprunt;
    }

    public void setIdEmprunt(int idEmprunt) {
        this.idEmprunt = idEmprunt;
    }


    public String afficherInfoEmptunt() {
        return this.idEmprunt + " - Emprunt : " + this.nom + " " + this.prenom;
    }

    public void emprunterLivre(Livre livre) {
        if (livre.isDisponible()) {
            livre.emprunterLivre();
        }
    }

    public void rendreLivre(Livre livre) {
        livre.renderLivre();
    }


}
