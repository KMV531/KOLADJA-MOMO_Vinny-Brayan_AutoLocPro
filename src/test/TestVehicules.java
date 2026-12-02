package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

import java.util.Scanner;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Saisir vehicule
        System.out.print("Vehicule : ");
        String vehicule = sc.nextLine();

        // Saisir marque
        System.out.print("Marque : ");
        String marque = sc.nextLine();

        // Saisir modele
        System.out.print("Modele : ");
        String modele = sc.nextLine();

        Vehicule v0 = new Vehicule();
        v0.afficherInfos();

        Vehicule v1 = new Vehicule(vehicule, marque, modele, 56.8);
        v1.afficherInfos();
        v1.rouler(250);
        System.out.print("Apres 250km : ");
        v1.afficherInfos();
        Vehicule v2 = new Vehicule(v1);
        v2.afficherInfos();

        // Tester equals()
        Vehicule vA = new Vehicule("XX-999-YY", "Toyota", "Yaris", 40.0);
        Vehicule vB = new Vehicule("XX-999-YY", "Peugeot", "208", 35.0);
        System.out.println("== : " + (vA == vB));           // doit afficher false
        System.out.println("equals : " + vA.equals(vB));    // doit afficher true

        // Afficher le compteur
        System.out.println("Vehicules crees : " + Vehicule.getCompteurVehicules());
        // Note : getCompteurVehicules() est static → on l'appelle sur la CLASSE, pas sur un objet

        // Tester les validations des setters
        vA.setKilometrage(-100);     // doit afficher ton message d'erreur et ne rien changer
        vA.setTarifJournalier(-50);  // idem

        // Tableau de 3 véhicules affiché avec for-each
        Vehicule[] flotteSimple = {
                new Vehicule("AA-001-BB", "Renault", "Clio", 35.0),
                new Vehicule("AA-002-BB", "Peugeot", "308", 45.0),
                new Vehicule("AA-003-BB", "Toyota", "Yaris", 40.0)
        };
        for (Vehicule v : flotteSimple) {
            System.out.println(v);   // appelle toString() automatiquement !
        }

        // --- Test polymorphisme ---
        System.out.println("\n=== Flotte polymorphe ===");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);   // toString() polymorphe
            if (v instanceof Moto) {
                Moto m = (Moto) v;   // downcast
                System.out.println("  → Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;   // downcast
                System.out.println("  → Peut transporter 800kg : " + u.peutTransporter(800));
            }
        }


        sc.close();
    }
}