package vehicules;

public class Vehicule {
    // TODO: Implement the Vehicule class
    String immatriculation;
    String marque;
    String modele;
    int kilometrage;
    double tarifJournalier;
    boolean disponible;

    // Constructeur par defaut
    public Vehicule() {
        System.out.println("Constructeur par defaut appele");
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        disponible = true;
        kilometrage = 0;
        tarifJournalier = 0.0;
    }

    // Constructeur d'initialisation
    public Vehicule(String immatriculation, String marque, String modele, double tarifJournalier) {
        System.out.println("Constructeur d'initialisation appele");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        disponible = true;
        kilometrage = 0;
    }

    // Constructeur de copie
    public Vehicule(Vehicule V) {
        if (V == null) {
            System.out.println("Constructeur de copie null, rien a afficher !");
            return;
        }
        System.out.println("Constructeur de copie appele");
        this.immatriculation = V.immatriculation;
        this.marque = V.marque;
        this.modele = V.modele;
        this.tarifJournalier = V.tarifJournalier;
        this.disponible = V.disponible;
        this.kilometrage = V.kilometrage;
    }

    // Methode d'instance pour ajouter km au kilometrage
    public void rouler(int km) {
        kilometrage += km;
    }

    // Methode d'instance
    public void afficherInfos() {
    System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", disponible=" + disponible + "}");
    }
}