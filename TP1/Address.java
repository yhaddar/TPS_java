public class Address {
    private int numero;
    private String rue;
    private String quartier;
    private String ville;
    private String payes;

    public Address(int numero, String rue, String quartier, String ville, String payes) {
        this.numero = numero;
        this.rue = rue;
        this.quartier = quartier;
        this.ville = ville;
        this.payes = payes;
    }

    public Address() {
        this.numero = 123456;
        this.rue = "rue";
        this.quartier = "quartier";
        this.ville = "ville";
        this.payes = "payes";
    }

    public Address(Address address) {
        this.numero = address.numero;
        this.rue = address.rue;
        this.quartier = address.quartier;
        this.ville = address.ville;
        this.payes = address.payes;
    }

    public String afficher() {
        return "numero : " + this.numero + " , rue : " + this.rue + ", quartier : " + this.quartier + ", ville : " + this.ville + " , payes : " + this.payes;
    }

    public int getNumero() { return numero; }
    public String getRue() { return rue; }
    public String getQuartier() { return quartier; }
    public String getVille() { return ville; }
    public String getPayes() { return payes; }

    public void setNumero(int numero) { this.numero = numero; }
    public void setRue(String rue) { this.rue = rue; }
    public void setQuartier(String quartier) { this.quartier = quartier; }
    public void setVille(String ville) { this.ville = ville; }
    public void setPayes(String payes) { this.payes = payes; }

    public String toString() {
        return "Address{" + "numero=" + numero +
                ", rue='" + rue + '\'' +
                ", quartier='" + quartier + '\'' +
                ", ville='" + ville + '\'' +
                ", payes='" + payes + '\'' +
                '}';
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        Address address = (Address) obj;
        return numero == address.numero &&
               java.util.Objects.equals(rue, address.rue) &&
               java.util.Objects.equals(quartier, address.quartier) &&
               java.util.Objects.equals(ville, address.ville) &&
               java.util.Objects.equals(payes, address.payes);
    }
}
