package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;
import vehicules.EtatVehicule;
import clients.Client;

public abstract class Vehicule implements Assurable, Reservable {
    // TODO: Implement the Vehicule class
    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;

    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";
    public static int getCompteurVehicules() {return compteurVehicules;}

    public abstract double calculerTarifLocation(int nbJours);
    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG]" + immatriculation + " : " + action);
    }

    private double franchise = 0;
    private boolean assure = false;

    // Constructeur par defaut
    public Vehicule() {
        System.out.println("Constructeur par defaut appele");
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        etat = EtatVehicule.DISPONIBLE;
        kilometrage = 0;
        tarifJournalier = 0.0;
        compteurVehicules++;
    }

    // Constructeur d'initialisation
    public Vehicule(String immatriculation, String marque, String modele, double tarifJournalier) {
        System.out.println("Constructeur d'initialisation appele");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        etat = EtatVehicule.DISPONIBLE;
        kilometrage = 0;
        compteurVehicules++;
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
        this.etat = V.etat;
        this.kilometrage = V.kilometrage;
        compteurVehicules++;
    }

    // Methode d'instance pour ajouter km au kilometrage
    public void rouler(int km) {
        kilometrage += km;
    }

    // Methode d'instance
    public void afficherInfos() {
    System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", etat=" + etat + "}");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }


    // Getter and Setter
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur: Kilometrage ne peut pas etre negatif ! Valeur negatif refuser.");
            return;
        }
        this.kilometrage = kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur: tarifJournalier ne peut pas etre negatif ! Valeur negatif refuser.");
            return;
        }
        this.tarifJournalier = tarifJournalier;
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;  // 3% du tarif journalier
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
        System.out.println("Assurance souscrite, franchise : " + montantFranchise + " EUR");
    }

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        etat = EtatVehicule.LOUE;
        journaliser("reservee par " + client.getNom() + " pour " + dureeJours + " jours");
    }

    @Override
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
        journaliser("liberee");
    }


}