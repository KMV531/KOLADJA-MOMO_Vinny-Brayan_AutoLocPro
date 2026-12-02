package vehicules;

public class Voiture extends Vehicule {

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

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
}
