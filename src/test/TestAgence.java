package test;

import agence.AgenceLocation;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import clients.Particulier;
import clients.Entreprise;
import contrats.ContratLocation;

public class TestAgence {
    public static void main(String[] args) {

        AgenceLocation agence = new AgenceLocation("AutoLoc Pro");

        // Ajout vehicules
        Voiture v1 = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Moto m1 = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire u1 = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        agence.ajouterVehicule(v1);
        agence.ajouterVehicule(m1);
        agence.ajouterVehicule(u1);

        // Ajout clients
        Particulier c1 = new Particulier("Dupont", "Marie", "P-001", "0612345678", 1990, true);
        Entreprise c2 = new Entreprise("Martin", "Paul", "P-002", "0698765432", 1985, "SARL Martin", "123456789");
        agence.ajouterClient(c1);
        agence.ajouterClient(c2);

        // Afficher flotte avant réservations
        agence.afficherFlotte();

        // Créer des contrats
        System.out.println("\n=== Creation des contrats ===");
        ContratLocation contrat1 = agence.creerContrat(c1, v1, 7);
        System.out.println(contrat1);

        ContratLocation contrat2 = agence.creerContrat(c2, u1, 3);
        System.out.println(contrat2);

        // Afficher flotte après réservations (états changés)
        System.out.println();
        agence.afficherFlotte();

        // Afficher contrats
        System.out.println();
        agence.afficherContrats();

        // Clôturer un contrat
        System.out.println("\n=== Cloture contrat 1 ===");
        contrat1.cloturerContrat();
        agence.afficherFlotte();
    }
}
