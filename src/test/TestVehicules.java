package test;

import vehicules.Vehicule;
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
        sc.close();
    }
}