package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = 0;

    // Constructeur
    public Voiture(String immat, String marque, String modele, double tarif,
                   int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Voiture appele");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
    }

    // toString()
    @Override
    public String toString() {
        return super.toString() + " | " + nombrePlaces + " places, " + typeCarburant
                + (boiteAutomatique ? ", BVA" : ", BVM");
    }

    @Override
    public String getCategorie() {
        return  "Voiture";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total *= 0.90;
        }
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
        System.out.println("Le vehicule est en cours de maintenance");
        this.etat = EtatVehicule.DISPONIBLE;
        System.out.println("Le vehicule est disponible");
         this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
    }

}
