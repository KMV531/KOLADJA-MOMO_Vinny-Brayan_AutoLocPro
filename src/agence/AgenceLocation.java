package agence;

import clients.Client;
import interfaces.Maintenable;
import vehicules.Vehicule;
import contrats.ContratLocation;
import java.util.ArrayList;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import clients.Particulier;
import clients.Entreprise;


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

    public void afficherClients() {
        System.out.println("=== Clients de " + nom + " ===");
        for (Client c : clients) {
            System.out.println(c);
        }
    }

    public void creerContratInteractif(java.util.Scanner sc) {
        System.out.println("=== Creer un contrat ===");
        for (int i = 0; i < flotte.size(); i++) {
            System.out.println(i + " - " + flotte.get(i));
        }
        System.out.print("Numero du vehicule : ");
        int iv = sc.nextInt();

        for (int i = 0; i < clients.size(); i++) {
            System.out.println(i + " - " + clients.get(i));
        }
        System.out.print("Numero du client : ");
        int ic = sc.nextInt();

        System.out.print("Nombre de jours : ");
        int nbJours = sc.nextInt();

        ContratLocation contrat = creerContrat(clients.get(ic), flotte.get(iv), nbJours);
        System.out.println("Contrat cree : " + contrat);
    }

    public void cloturerContratInteractif(java.util.Scanner sc) {
        if (contrats.isEmpty()) {
            System.out.println("Aucun contrat.");
            return;
        }
        for (int i = 0; i < contrats.size(); i++) {
            System.out.println(i + " - " + contrats.get(i));
        }
        System.out.print("Numero du contrat a cloturer : ");
        int ic = sc.nextInt();
        contrats.get(ic).cloturerContrat();
        System.out.println("Contrat cloture.");
    }

    public void afficherContrats() {
        System.out.println("=== Contrats de " + nom + " ===");
        for (ContratLocation c : contrats) {
            System.out.println(c);
        }
    }

    public void afficherVehiculesDisponibles() {
        System.out.println("=== Vehicules disponibles ===");
        for (Vehicule v : flotte) {
            if (v.isDisponible()) {
                System.out.println(v);
            }
        }
    }

    public void afficherVehiculesAEntretenir() {
        System.out.println("=== Vehicules a entretenir ===");
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable && ((Maintenable) v).necessiteEntretien()) {
                System.out.println(v);
            }
        }
    }

    public void effectuerEntretienInteractif(java.util.Scanner sc) {
        ArrayList<Vehicule> vehiculesAEntretenir = new ArrayList<>();
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable && ((Maintenable) v).necessiteEntretien()) {
                vehiculesAEntretenir.add(v);
            }
        }

        if (vehiculesAEntretenir.isEmpty()) {
            System.out.println("Aucun vehicule a entretenir.");
            return;
        }

        System.out.println("=== Vehicules a entretenir ===");
        for (int i = 0; i < vehiculesAEntretenir.size(); i++) {
            System.out.println(i + " - " + vehiculesAEntretenir.get(i));
        }
        System.out.print("Numero du vehicule a entretenir : ");
        int iv = sc.nextInt();
        ((Maintenable) vehiculesAEntretenir.get(iv)).effectuerEntretien();
    }

    public void afficherStatistiques() {
        System.out.println("=== Statistiques de " + nom + " ===");
        System.out.println("Vehicules : " + flotte.size());
        System.out.println("Clients : " + clients.size());
        System.out.println("Contrats : " + contrats.size());
        double totalCA = 0;
        for (ContratLocation c : contrats) {
            totalCA += c.getMontantTotal();
        }
        System.out.printf("Chiffre d'affaires : %.2f EUR%n", totalCA);
    }

    public void afficherCatalogueParCategorie() {
        String[] categories = {"Voiture", "Moto", "Utilitaire", "Luxe"};
        for (String categorie : categories) {
            System.out.println("--- " + categorie + " ---");
            for (Vehicule v : flotte) {
                if (v.getCategorie().equals(categorie)) {
                    System.out.println(v);
                }
            }
        }
    }

    public void ajouterVehiculeInteractif(java.util.Scanner sc) {
        System.out.println("Type : 1=Voiture, 2=Moto, 3=Utilitaire");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Immatriculation : "); String immat = sc.nextLine();
        System.out.print("Marque : "); String marque = sc.nextLine();
        System.out.print("Modele : "); String modele = sc.nextLine();
        System.out.print("Tarif journalier : "); double tarif = sc.nextDouble();

        switch (type) {
            case 1:
                System.out.print("Nb places : "); int places = sc.nextInt(); sc.nextLine();
                System.out.print("Carburant : "); String carburant = sc.nextLine();
                System.out.print("Boite auto (true/false) : "); boolean auto = sc.nextBoolean();
                flotte.add(new Voiture(immat, marque, modele, tarif, places, carburant, auto));
                break;
            case 2:
                System.out.print("Cylindree : "); int cyl = sc.nextInt();
                flotte.add(new Moto(immat, marque, modele, tarif, cyl));
                break;
            case 3:
                System.out.print("Volume (m3) : "); double vol = sc.nextDouble();
                System.out.print("Capacite (kg) : "); double cap = sc.nextDouble();
                flotte.add(new Utilitaire(immat, marque, modele, tarif, vol, cap));
                break;
            default: System.out.println("Type invalide.");
        }
        System.out.println("Vehicule ajoute.");
    }

    public void ajouterClientInteractif(java.util.Scanner sc) {
        System.out.println("Type : 1=Particulier, 2=Entreprise");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Nom : "); String nom = sc.nextLine();
        System.out.print("Prenom : "); String prenom = sc.nextLine();
        System.out.print("Numero permis : "); String permis = sc.nextLine();
        System.out.print("Telephone : "); String tel = sc.nextLine();
        System.out.print("Annee naissance : "); int annee = sc.nextInt();

        switch (type) {
            case 1:
                System.out.print("Assure plus d'1 an (true/false) : "); boolean assure = sc.nextBoolean();
                clients.add(new Particulier(nom, prenom, permis, tel, annee, assure));
                break;
            case 2:
                sc.nextLine();
                System.out.print("Nom societe : "); String societe = sc.nextLine();
                System.out.print("SIRET : "); String siret = sc.nextLine();
                clients.add(new Entreprise(nom, prenom, permis, tel, annee, societe, siret));
                break;
            default: System.out.println("Type invalide.");
        }
        System.out.println("Client ajoute.");
    }



}
