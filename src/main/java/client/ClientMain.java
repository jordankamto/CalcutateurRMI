/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import interfaces.CalculatorInterface;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 *
 * @author steve
 */
public class ClientMain {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            CalculatorInterface calculator = (CalculatorInterface) registry.lookup("CalculatorService");

            Scanner scanner = new Scanner(System.in);
            System.out.println("=== Calculatrice RMI ===");

            while (true) {
                System.out.println("\nChoisissez une operation :");
                System.out.println("\n1. Addition");
                System.out.println("\n2. Soustraction");
                System.out.println("\n3. Multiplication");
                System.out.println("\n4. Division");
                System.out.println("\n0. Quitter");
                System.out.print("\n> ");

                int choix = scanner.nextInt();
                if (choix == 0) {
                    break;
                }

                System.out.print("Entrez le premier nombre : ");
                double a = scanner.nextDouble();
                System.out.print("Entrez le second nombre : ");
                double b = scanner.nextDouble();

                double resultat = 0;

                switch (choix) {
                    case 1 ->
                        resultat = calculator.add(a, b);
                    case 2 ->
                        resultat = calculator.subtract(a, b);
                    case 3 ->
                        resultat = calculator.multiply(a, b);
                    case 4 ->
                        resultat = calculator.divide(a, b);
                    default ->
                        System.out.println("Choix non valide");
                }
                System.err.println("Resultat = " + resultat);
            }

            System.err.println("Fin du programme");
            scanner.close();

        } catch (Exception e) {
            System.err.println("Erreur cote client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
