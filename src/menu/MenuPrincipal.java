package menu;

import agence.AgenceLocation;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import clients.Particulier;
import clients.Entreprise;
import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AgenceLocation agence = new AgenceLocation("AutoLoc Pro");
        agence.ajouterVehicule(new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false));
        agence.ajouterVehicule(new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689));
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agence.ajouterClient(new Particulier("Dupont", "Marie", "P-001", "0612345678", 1990, true));
        agence.ajouterClient(new Entreprise("Martin", "Paul", "P-002", "0698765432", 1985, "SARL Martin", "123456789"));

        int choix = -1;
        while (choix != 0) {
            System.out.println("\n========== AUTOLOC PRO ==========");
            System.out.println("1. Ajouter un vehicule");
            System.out.println("2. Ajouter un client");
            System.out.println("3. Louer un vehicule");
            System.out.println("4. Retourner un vehicule");
            System.out.println("5. Afficher la flotte complete");
            System.out.println("6. Afficher les vehicules disponibles");
            System.out.println("7. Afficher les vehicules a entretenir");
            System.out.println("8. Effectuer l'entretien d'un vehicule");
            System.out.println("9. Afficher les statistiques");
            System.out.println("10. Afficher le catalogue par categorie");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1: agence.ajouterVehiculeInteractif(sc); break;
                case 2: agence.ajouterClientInteractif(sc); break;
                case 3: agence.creerContratInteractif(sc); break;
                case 4: agence.cloturerContratInteractif(sc); break;
                case 5: agence.afficherFlotte(); break;
                case 6: agence.afficherVehiculesDisponibles(); break;
                case 7: agence.afficherVehiculesAEntretenir(); break;
                case 8: agence.effectuerEntretienInteractif(sc); break;
                case 9: agence.afficherStatistiques(); break;
                case 10: agence.afficherCatalogueParCategorie(); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }
        }
        sc.close();
    }
}
