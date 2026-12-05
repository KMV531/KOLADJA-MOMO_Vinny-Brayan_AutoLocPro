package agence;

import clients.Client;
import vehicules.Vehicule;
import contrats.ContratLocation;
import java.util.ArrayList;

public class AgenceLocation {
    private String nom;
    private ArrayList<Vehicule> flotte;
    private ArrayList<Client> clients;
    private ArrayList<ContratLocation> contrats;

    public AgenceLocation(String nom) {
        this.nom = nom;
        this.flotte = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.contrats = new ArrayList<>();
    }

    public void ajouterVehicule(Vehicule v) {
        flotte.add(v);
    }

    public void ajouterClient(Client c) {
        clients.add(c);
    }

    public ContratLocation creerContrat(Client client, Vehicule vehicule, int nbJours) {
        ContratLocation contrat = new ContratLocation(client, vehicule, nbJours);
        vehicule.reserver(client, nbJours);
        contrats.add(contrat);
        return contrat;
    }

    public void afficherFlotte() {
        System.out.println("=== Flotte de " + nom + " ===");
        for (Vehicule v : flotte) {
            System.out.println(v);
        }
    }

    public void afficherContrats() {
        System.out.println("=== Contrats de " + nom + " ===");
        for (ContratLocation c : contrats) {
            System.out.println(c);
        }
    }
}
