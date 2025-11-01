/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import interfaces.CalculatorInterface;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 *
 * @author steve
 */
public class ServerMain {

    public static void main(String[] args) {
        try {
            CalculatorInterface calculator = new CalculatorImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CalculatorService", calculator);
            System.out.println("Serveur RMI pret et en attente de calculs...");
        } catch (Exception e) {
            System.err.println("Erreur cote serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
