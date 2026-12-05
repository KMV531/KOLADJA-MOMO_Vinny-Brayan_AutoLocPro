package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import clients.Particulier;

public class TestVehicules {
    public static void main(String[] args) {

        // --- Flotte polymorphe ---
        System.out.println("=== Flotte polymorphe ===");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            System.out.println("  Categorie : " + v.getCategorie());
            System.out.println("  Tarif 3 jours : " + v.calculerTarifLocation(3) + " EUR");
            System.out.println("  Tarif 7 jours : " + v.calculerTarifLocation(7) + " EUR");
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("  Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("  Peut transporter 800kg : " + u.peutTransporter(800));
            }
        }

        // --- Test Maintenable ---
        System.out.println("\n=== Test Maintenable ===");
        Voiture v1 = new Voiture("BB-001-CC", "Renault", "Clio", 35.0, 5, "Essence", false);
        v1.planifierEntretien(10000);
        System.out.println("Necessite entretien (0 km) : " + v1.necessiteEntretien());
        v1.rouler(10500);
        System.out.println("Necessite entretien (10500 km) : " + v1.necessiteEntretien());
        v1.effectuerEntretien();

        // --- Test Assurable ---
        System.out.println("\n=== Test Assurable ===");
        Voiture v2 = new Voiture("CC-002-DD", "Toyota", "Yaris", 40.0, 5, "Hybride", true);
        System.out.println("Assure : " + v2.estAssure());
        System.out.println("Prime : " + v2.calculerPrimeAssurance() + " EUR");
        v2.souscrireAssurance(500.0);
        System.out.println("Assure apres souscription : " + v2.estAssure());

        // --- Test Reservable ---
        System.out.println("\n=== Test Reservable ===");
        Particulier client = new Particulier("Dupont", "Marie", "P-123456", "0612345678", 1990, true);
        System.out.println("Disponible : " + v2.estDisponiblePourReservation());
        v2.reserver(client, 5);
        System.out.println("Disponible apres reservation : " + v2.estDisponiblePourReservation());
        v2.libererReservation();
        System.out.println("Disponible apres liberation : " + v2.estDisponiblePourReservation());

        System.out.println("\nVehicules crees : " + Vehicule.getCompteurVehicules());
    }
}
