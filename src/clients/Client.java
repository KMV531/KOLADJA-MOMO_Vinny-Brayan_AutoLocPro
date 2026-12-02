package clients;

public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    private static int compteurClients = 0;
    public static int getCompteurClients() { return compteurClients; }

    public double calculerRemise() {
        return  0.0;
    }

    // Constructeur par defaut
    public Client() {
        System.out.println("Constructeur par defaut appele");
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        compteurClients++;
    }

    // Constructeur d'initialisation
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        System.out.println("Constructeur d'initialisation appele");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

    // Constructeur de copie
    public Client(Client client) {
        System.out.println("Constructeur de copie appele");
        this.nom = client.nom;
        this.prenom = client.prenom;
        this.numeroPermis = client.numeroPermis;
        this.telephone = client.telephone;
        this.anneeNaissance = client.anneeNaissance;
        compteurClients++;
    }

    @Override
    public String toString() {
        return "Client{nom='" + nom + "', prenom='" + prenom + "', permis='" + numeroPermis + "', tel='" + telephone + "', annee=" + anneeNaissance + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public int hashCode() {
        return numeroPermis.hashCode();
    }

    // Methode d'instance
    public  int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    // Methode d'affichage
    public void afficherInfos() {
        System.out.println("Bonjour, je m'appelle='" + nom + " " + prenom + "', je suis immatriculer au numero='" + numeroPermis + "', vous pouvez me contactez au numero='" + telephone + "', je suis ne en='" + anneeNaissance + "'");
    }

    // Getter and Setter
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

    public String getNumeroPermis() {
        return numeroPermis;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }
}