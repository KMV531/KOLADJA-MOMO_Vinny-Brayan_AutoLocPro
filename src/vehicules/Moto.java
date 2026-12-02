package vehicules;

public class Moto extends Vehicule {
    private int cylindree;
    public boolean necessitePermisA2OuA() {return cylindree > 125;}

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur Moto appele");
        this.cylindree = cylindree;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + cylindree + " cm3";
    }
}