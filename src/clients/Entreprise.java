package clients;

public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    public Entreprise(String nom, String prenom, String numeroPermis,
                       String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur Entreprise appele");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    @Override
    public double calculerRemise() {
        return 0.10;
    }

    @Override
    public String toString() {
        return super.toString() + " | Entreprise: " + raisonSociale + ", SIRET: " + siret;}
}
