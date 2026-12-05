package contrats;

import clients.Client;
import vehicules.Vehicule;

public class ContratLocation {
    private int id;
    private Client client;
    private Vehicule vehicule;
    private int nbJours;
    private double montantTotal;
    private static int compteurContrats = 0;

    public ContratLocation(Client client, Vehicule vehicule, int nbJours) {
        this.client = client;
        this.vehicule = vehicule;
        this.nbJours = nbJours;
        this.id = ++compteurContrats;
        this.montantTotal = vehicule.calculerTarifLocation(nbJours) * (1 - client.calculerRemise());
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void cloturerContrat() {
        vehicule.libererReservation();
    }

    @Override
    public String toString() {
        return String.format("Contrat #%d | %s %s | %s | %d jours | %.2f EUR",
                id, client.getNom(), client.getPrenom(),
                vehicule.getImmatriculation(), nbJours, montantTotal);
    }
}