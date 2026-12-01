package clients;

public class Client {
    String nom;
    String prenom;
    String numeroPermis;
    String telephone;
    int anneeNaissance;

    // Constructeur par defaut
    public Client() {
        System.out.println("Constructeur par defaut appele");
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
    }

    // Constructeur d'initialisation
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        System.out.println("Constructeur d'initialisation appele");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
    }

    // Constructeur de copie
    public Client(Client client) {
        System.out.println("Constructeur de copie appele");
        this.nom = client.nom;
        this.prenom = client.prenom;
        this.numeroPermis = client.numeroPermis;
        this.telephone = client.telephone;
        this.anneeNaissance = client.anneeNaissance;
    }

    // Methode d'instance
    public  int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    // Methode d'affichage
    public void afficherInfos() {
        System.out.println("Bonjour, je m'appelle='" + nom + " " + prenom + "', je suis immatriculer au numero='" + numeroPermis + "', vous pouvez me contactez au numero='" + telephone + "', je suis ne en='" + anneeNaissance + "'");
    }
}