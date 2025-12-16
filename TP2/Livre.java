public class Livre {
    private String title;
    private String auteur;
    private int anneePublication;
    private boolean disponible;


    public Livre(String title, String auteur, int anneePublication) {
        this.title = title;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.disponible = true;
    }

    public String afficherLivre(){
        return "Livre " + this.title + " auteur : " + this.auteur + " anne publication : " + this.anneePublication + "disponibilite : " + this.disponible;
    }

    public void emprunterLivre(){
        if(this.disponible) {
            this.disponible = false;
            System.out.println("ce livre a été emprunté");
        }else {
            System.out.println("ce livre n'est pas disponible");
        }
    }

    public void renderLivre(){
        if(!this.disponible)
            this.disponible = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
