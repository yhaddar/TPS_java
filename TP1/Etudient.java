public class Etudient {
    private String CNE;
    private String nom;
    private String address;

    private int numero = 0;

    public Etudient(String CNE, String nom, String address) {
        this.CNE = CNE;
        this.nom = nom;
        this.address = address;
    }

    public Etudient() {
        this.CNE = "CNE";
        this.nom = "nom";
        this.address = "addrees";
    }

    public Etudient(Etudient et) {
        this.CNE = et.CNE;
        this.nom = et.nom;
        this.address = et.address;
    }

    public String getCNE() {
        return CNE;
    }

    public String getNom() {
        return nom;
    }

    public String getAddress() {
        return address;
    }

    public void setCNE(String CNE) {
        this.CNE = CNE;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumero(){
        return this.numero;
    }

    public String toString() {
        this.numero++;
        return "Etudient{" +
                "CNE='" + CNE + '\'' +
                ", nom='" + nom + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public boolean equals(Object o) {
        this.numero++;
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Etudient etudient = (Etudient) o;

        if (!CNE.equals(etudient.CNE))
            return false;
        return address.equals(etudient.CNE);
    }

    public String afficherCoordonnees() {
        this.numero++;
        return "CNE : " + this.CNE + " , nom : " + this.nom + " , address : " + this.address;
    }

}
