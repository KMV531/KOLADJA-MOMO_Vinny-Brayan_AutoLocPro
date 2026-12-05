package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    public boolean peutTransporter(double poidsKg) {return poidsKg <= capaciteCharge;}
    private int kmProchainEntretien = 0;

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Utilitaire appele");
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + volumeChargement + "m3, " + capaciteCharge + "kg";
    }

    @Override
    public String getCategorie() {
        return  "Utilitaire";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours + 20;
        return total;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        System.out.println("L'Utilitaire est en cours de maintenance");
        this.etat = EtatVehicule.DISPONIBLE;
        System.out.println("L'Utilitaire est disponible");
        this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
    }
}