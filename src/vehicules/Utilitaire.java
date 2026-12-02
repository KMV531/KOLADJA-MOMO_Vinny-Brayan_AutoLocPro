package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement;
    private double capaciteCharge;
    public boolean peutTransporter(double poidsKg) {return poidsKg <= capaciteCharge;}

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

}