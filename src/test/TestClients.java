package  test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {
    public static void main(String[] args) {
        Client c0 = new Client();
        c0.afficherInfos();
        Client c1 = new Client("Jean", "Dupont", "2036yrut", "05678389", 1998);
        System.out.println("Age de c1 : " + c1.calculerAge(2026));
        Client c2 = new Client(c1);
        c1.afficherInfos();
        c2.afficherInfos();

        // Tester equals() sur numeroPermis
        Client cA = new Client("Alice", "Martin", "PERM-001", "0600000001", 1995);
        Client cB = new Client("Bob", "Durand", "PERM-001", "0600000002", 1990);
        System.out.println("== : " + (cA == cB));
        System.out.println("equals : " + cA.equals(cB));   // true car même numeroPermis

        // Compteur
        System.out.println("Clients crees : " + Client.getCompteurClients());

        // --- Test Particulier et Entreprise ---
        System.out.println("\n=== Clients polymorphes ===");
        Client[] clients = {
                new Particulier("Alice", "Martin", "P-001", "0600000001", 1995, true),
                new Entreprise("Bob", "Durand", "P-002", "0600000002", 1980, "TechCorp", "12345678901234")
        };
        for (Client c : clients) {
            System.out.println(c);
            System.out.println("  → Remise : " + (c.calculerRemise() * 100) + "%");
        }
    }
}