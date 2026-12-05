package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    public boolean necessitePermisA2OuA() {return cylindree > 125;}
    private int kmProchainEntretien = 0;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Moto appele");
        this.cylindree = cylindree;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + cylindree + " cm3";
    }

    @Override
    public String getCategorie() {
        return  "Moto";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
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
        System.out.println("La moto est en cours de maintenance");
        this.etat = EtatVehicule.DISPONIBLE;
        System.out.println("La moto est disponible");
        this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
    }
}