package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        System.out.println("Constructeur VehiculeLuxe appele");
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

    @Override
    public String toString() {

        return super.toString() + " | LUXE" + (chauffeurInclus ? ", avec chauffeur" : "");
    }

    @Override
    public String getCategorie() {
        return  "Luxe";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total += 80 * nbJours;
        }
        return total;
    }

}