package clients;

public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    public Particulier(String nom, String prenom, String numeroPermis,
                       String telephone, int anneeNaissance, boolean estAssure) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Particulier appele");
        this.estAssurePlusUnAn = estAssure;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString() {
        return super.toString() + " | Particulier, assure>1an: " + estAssurePlusUnAn;
    }
}
